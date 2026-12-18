package com.jetnsync.testeragp9.network_simulator.presentation.components

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class NetworkSimulatorState {
    var simulatorDialogVisible by mutableStateOf(false)
        private set

    fun launch(){
        simulatorDialogVisible = true
    }
    fun dismiss(){
        simulatorDialogVisible = false
    }
}