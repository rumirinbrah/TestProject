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
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jetnsync.testeragp9.network_simulator.presentation.NetworkSimulationSettingsDialog
import com.jetnsync.testeragp9.network_simulator.retrofit.MealApi
import com.jetnsync.testeragp9.network_simulator.retrofit.MealRepository
import com.jetnsync.testeragp9.util.logD
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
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
            client.newBuilder().addInterceptor(NetworkSimulatorInterceptor(networkSimulator))

        this.client = Retrofit.Builder().baseUrl("https://www.themealdb.com/api/json/v1/1/")
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .client(clientBuilder.build()).build()

        return this.client!!
    }
}
sealed interface UIEvents{
    data class Error(val error : String) : UIEvents
}
class NetworkCallerViewModel(
//    private val mealRepository: MealRepository
) : ViewModel() {
    val networkSimulator = NetworkSimulatorImpl(viewModelScope)
    val client = RetrofitCreator.getClient(networkSimulator)

    private val _events = Channel<UIEvents>()
    val events = _events.receiveAsFlow()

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
                this@NetworkCallerViewModel.logD {
                    "getCats : Request completed in $timeMillis"
                }
            } catch (e: Exception) {
                _events.send(UIEvents.Error(e.message ?: "Error unknown"))
            }
        }
    }
    fun changeConfig(config: NetworkSimulationConfig){
        networkSimulator.updateConfig(config)
    }
}


@Composable
fun NetworkCaller(
    modifier: Modifier = Modifier,
    onEvent : (event : UIEvents)->Unit
) {
    val viewModel = viewModel<NetworkCallerViewModel>()
    val events = viewModel.events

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

        Button(
            onClick = {
                dialogVisible = true
            }) {
            Text("Change config")
        }

    }
    if(dialogVisible){
        NetworkSimulationSettingsDialog(
            onDismiss = {
                dialogVisible = false
            },
            onConfigChange = {
                dialogVisible = false
                viewModel.changeConfig(it)
            },
            currentProfile = NetworkProfile.GOOD
        )
    }
}



