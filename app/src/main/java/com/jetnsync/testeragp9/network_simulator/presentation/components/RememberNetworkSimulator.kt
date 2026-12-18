package com.jetnsync.testeragp9.network_simulator.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier

@Composable
fun rememberNetworkSimulator(modifier: Modifier = Modifier) : NetworkSimulatorState {
    return remember {
        NetworkSimulatorState()
    }
}