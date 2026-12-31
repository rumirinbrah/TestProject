package com.jetnsync.testeragp9.network_simulator.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.jetnsync.testeragp9.network_simulator.NetworkSimulator
import com.jetnsync.testeragp9.network_simulator.api.NetworkSimulatorDefault

@Composable
fun rememberNetworkSimulator(
    simulator : NetworkSimulator = NetworkSimulatorDefault.defaultSimulator
) : NetworkSimulatorState {
    val config = simulator.config.collectAsStateWithLifecycle()
    val isOnline = simulator.isOnline.collectAsStateWithLifecycle()

    return rememberSaveable(
        saver = NetworkSimulatorState.saver(
            simulator = simulator ,
            profileConfig = config ,
            isOnline = isOnline
        )
    ) {
        NetworkSimulatorState(
            simulator = simulator,
            _profileConfig = config,
            _isOnline = isOnline
        )
    }
}