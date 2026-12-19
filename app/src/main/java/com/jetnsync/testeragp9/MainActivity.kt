package com.jetnsync.testeragp9

import android.os.Bundle
import android.widget.Toast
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
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jetnsync.testeragp9.animation.FlipAnimation
import com.jetnsync.testeragp9.network_simulator.NetworkCaller
import com.jetnsync.testeragp9.network_simulator.UIEvents
import com.jetnsync.testeragp9.network_simulator.presentation.NetworkSimulatorFab
import com.jetnsync.testeragp9.network_simulator.presentation.components.rememberNetworkSimulator
import com.jetnsync.testeragp9.ui.theme.TesterAGP9Theme
import com.jetnsync.testeragp9.ultra_ship.api.rememberUltraShipState
import com.jetnsync.testeragp9.ultra_ship.presentation.SduiScreen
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
                    ) {
//                        NetworkCaller(
//                            simulatorState = state,
//                            onEvent = {
//                                when (it) {
//                                    is UIEvents.Error -> {
//                                        scope.launch {
//                                            snackbar.showSnackbar(it.error)
//                                        }
//                                    }
//                                }
//                            }
//                        )
//                        NetworkSimulatorFab(
//                            Modifier.align(Alignment.BottomEnd)
//                                .padding(8.dp),
//                            onClick = {
//                                state.launch()
//                            }
//                        )
                        SduiScreen(
                            schema = "",
                            ultraShipState = rememberUltraShipState(true)
                        ) {
                            Toast.makeText(context , "Action : $it!" , Toast.LENGTH_SHORT).show()
                        }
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