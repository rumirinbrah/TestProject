package com.jetnsync.testeragp9

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.jetnsync.testeragp9.network_simulator.NetworkCaller
import com.jetnsync.testeragp9.network_simulator.UIEvents
import com.jetnsync.testeragp9.network_simulator.presentation.NetworkSimulatorFab
import com.jetnsync.testeragp9.network_simulator.api.rememberNetworkSimulator
import com.jetnsync.testeragp9.network_simulator.presentation.DraggableNetworkSimulatorFab
import com.jetnsync.testeragp9.ui.theme.TesterAGP9Theme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TesterAGP9Theme {
                val snackbar = remember() {
                    SnackbarHostState()
                }
                val scope = rememberCoroutineScope()
                val context = LocalContext.current
                val state = rememberNetworkSimulator()
                var parentSize by remember {
                    mutableStateOf(IntSize.Zero)
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize() ,
                    snackbarHost = {
                        SnackbarHost(snackbar)
                    }
                ) { innerPadding ->
                    Box(
                        Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .onGloballyPositioned{
                                parentSize = it.size
                            }
                    ) {
                        NetworkCaller(
                            simulatorState = state,
                            onEvent = {
                                when (it) {
                                    is UIEvents.Error -> {
                                        scope.launch {
                                            snackbar.showSnackbar(it.error)
                                        }
                                    }
                                }
                            }
                        )
                        DraggableNetworkSimulatorFab(
                            Modifier
//                                .align(Alignment.BottomEnd)
                            ,
                            parentSize = parentSize,
                            onClick = {
                                state.launch()
                            }
                        )
//                        SduiScreen(
//                            schema = "",
//                            ultraShipState = rememberUltraShipState(true)
//                        ) {
//                            Toast.makeText(context , "Action : $it!" , Toast.LENGTH_SHORT).show()
//                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String , modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!" ,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TesterAGP9Theme {
        Greeting("Android")
    }
}