package com.jetnsync.testeragp9.network_simulator.presentation.components

import androidx.compose.runtime.Stable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.setValue
import com.jetnsync.testeragp9.network_simulator.NetworkProfile
import com.jetnsync.testeragp9.network_simulator.NetworkSimulator

@Stable
class NetworkSimulatorState(
    private val simulator: NetworkSimulator ,
    private val _profileConfig : State<NetworkProfile> ,
    private val _isOnline : State<Boolean> ,
) {
    var simulatorDialogVisible by mutableStateOf(false)
        private set
    val profileConfig by _profileConfig
    val isOnline by _isOnline

    fun launch(){
        simulatorDialogVisible = true
    }
    fun dismiss(){
        simulatorDialogVisible = false
    }
    fun updateProfile(profile: NetworkProfile){
        simulator.updateProfile(profile)
    }

    companion object {
        /**
         * Keeps the dialog visibility across activity recreation.
         *
         * Profile and online status are not saved: the simulator owns them, so they are
         * passed in again on restore.
         *
         * @author zyzz
         */
        fun saver(
            simulator : NetworkSimulator ,
            profileConfig : State<NetworkProfile> ,
            isOnline : State<Boolean>
        ) : Saver<NetworkSimulatorState , Boolean> = Saver(
            save = {
                it.simulatorDialogVisible
            } ,
            restore = { wasDialogVisible ->
                NetworkSimulatorState(
                    simulator = simulator ,
                    _profileConfig = profileConfig ,
                    _isOnline = isOnline
                ).apply {
                    if (wasDialogVisible) {
                        launch()
                    }
                }
            }
        )
    }
}