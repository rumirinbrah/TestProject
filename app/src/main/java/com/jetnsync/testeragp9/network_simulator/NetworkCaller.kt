package com.jetnsync.testeragp9.network_simulator

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jetnsync.testeragp9.network_simulator.api.NetworkSimulator
import com.jetnsync.testeragp9.network_simulator.interceptors.NetworkSimulatorInterceptor
import com.jetnsync.testeragp9.network_simulator.interceptors.ThrottlingInterceptor
import com.jetnsync.testeragp9.network_simulator.presentation.NetworkSimulationSettingsDialogV2
import com.jetnsync.testeragp9.network_simulator.api.NetworkSimulatorState
import com.jetnsync.testeragp9.network_simulator.retrofit.MealApi
import com.jetnsync.testeragp9.network_simulator.retrofit.MealRepository
import com.jetnsync.testeragp9.network_simulator.util.SimulatorLogger.logD
import com.jetnsync.testeragp9.network_simulator.util.SimulatorLogger.logI
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlin.system.measureTimeMillis

object RetrofitCreator {
    private var client: Retrofit? = null

    fun getClient(networkSimulator: NetworkSimulator): Retrofit {
        if (client != null) {
            return client!!
        }
        val json = Json {
            ignoreUnknownKeys = true
        }
        val client = OkHttpClient()
        val clientBuilder =
            client.newBuilder()
                .addInterceptor(NetworkSimulatorInterceptor(networkSimulator))
                .addNetworkInterceptor(ThrottlingInterceptor(networkSimulator))

        this.client = Retrofit.Builder().baseUrl("https://www.themealdb.com/api/json/v1/1/")
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .client(clientBuilder.build()).build()

        return this.client!!
    }
}
sealed interface UIEvents{
    data class Error(val error : String) : UIEvents
}
data class NetworkCallerState(
    val profile : NetworkProfile = NetworkProfile.GOOD
)
class NetworkCallerViewModel(
//    private val mealRepository: MealRepository
) : ViewModel() {
    val networkSimulator = NetworkSimulatorImpl(viewModelScope)
    val client = RetrofitCreator.getClient(networkSimulator)

    private val _state = MutableStateFlow(NetworkCallerState())
    val state = _state.asStateFlow()


    private val _events = Channel<UIEvents>()
    val events = _events.receiveAsFlow()

    init {
        observeNetworkProfile()
    }

    private fun observeNetworkProfile() {
        viewModelScope.launch {
            networkSimulator.config.collect {profile->
                _state.update {
                    NetworkCallerState(profile)
                }
            }
        }
    }

    fun getCats() {
        viewModelScope.launch {
            val mealRepository = MealRepository(
                client.create(MealApi::class.java)
            )
            try {
                val timeMillis = measureTimeMillis {
                    val cats = mealRepository.getCats()
                    this@NetworkCallerViewModel.logD {
                        "getCats : Cats loaded : ${cats.categories}"
                    }
                }
                this@NetworkCallerViewModel.logI {
                    "getCats : Request completed in $timeMillis"
                }
            } catch (e: Exception) {
                _events.send(UIEvents.Error(e.message ?: "Error unknown"))
            }
        }
    }
    fun changeConfig(profile: NetworkProfile){
        networkSimulator.updateProfile(profile)
    }
}


@Composable
fun NetworkCaller(
    modifier: Modifier = Modifier,
    simulatorState: NetworkSimulatorState,
    onEvent : (event : UIEvents)->Unit
) {
    val viewModel = viewModel<NetworkCallerViewModel>()
    val events = viewModel.events
    val state by viewModel.state.collectAsStateWithLifecycle()

    var dialogVisible by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(Unit) {
        events.collect { 
            onEvent(it)
        }
    }

    Column(
        modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = {
                viewModel.getCats()
            }) {
            Text("Load")
        }
    }
    if(simulatorState.simulatorDialogVisible){
        NetworkSimulationSettingsDialogV2(
            onDismiss = {
                simulatorState.dismiss()
            },
            onProfileChange = {
                simulatorState.dismiss()
                viewModel.changeConfig(it)
            },
            currentProfile = state.profile
        )
    }
}



