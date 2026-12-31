package com.jetnsync.testeragp9.network_simulator

import com.jetnsync.testeragp9.network_simulator.api.NetworkSimulator
import com.jetnsync.testeragp9.network_simulator.util.SimulatorLogger.logD
import com.jetnsync.testeragp9.network_simulator.util.SimulatorLogger.logE
import com.jetnsync.testeragp9.network_simulator.util.SimulatorLogger.logI
import com.jetnsync.testeragp9.network_simulator.util.SimulatorLogger.logW
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.random.Random

class NetworkSimulatorImpl(
    private val scope : CoroutineScope
) : NetworkSimulator {
    private val _isOnline = MutableStateFlow(true)

    override val isOnline: StateFlow<Boolean>
        get() = _isOnline.asStateFlow()

    private val _config = MutableStateFlow(NetworkProfile.POOR)

    override val config: StateFlow<NetworkProfile>
        get() = _config.asStateFlow()

    private var connectivityJob : Job? = null

    init {
        updateProfile(NetworkProfile.VERY_POOR)
    }

    override fun updateProfile(profile: NetworkProfile) {
        logI {
            "updateConfig : $profile"
        }
        _config.update {
            profile
        }
        connectivityJob?.cancel()
        connectivityJob = when{
            //======== OFFLINE PROFILE =======
            profile.config.failureRate==1f ->{
                _isOnline.update { false }
                null
            }

            //======== HAS CYCLE =======
            profile.config.onlineTimeMs !=null && profile.config.offlineTimeMs !=null -> {
                doConnectivityCycle(profile.config)
            }

            //======== NO CYCLES =======
            else -> {
                _isOnline.update { true }
                null
            }
        }

    }
    private fun doConnectivityCycle(config: NetworkSimulationConfig) : Job{
        return scope.launch {
            require(config.onlineTimeMs!=null && config.offlineTimeMs!=null){
                logE {
                    "doConnectivityCycle : Invalid config!"
                }
                throw RuntimeException("Wrong NetworkSimulator config!!")
            }

            logD {
                "doConnectivityCycle : Starting cycle..."
            }
            while(this.isActive){
                //======== ONLINE =======
                _isOnline.update { true }
                val onlineTime = Random.nextLong(
                    config.onlineTimeMs.first ,
                    config.onlineTimeMs.last
                )
                logI {
                    "doConnectivityCycle : Going online for $onlineTime"
                }
                delay(onlineTime)

                //======== OFFLINE =======
                _isOnline.update { false }
                val offlineTime = Random.nextLong(config.offlineTimeMs.first, config.offlineTimeMs.last)
                logW {
                    "doConnectivityCycle : Going offline for $offlineTime"
                }
                delay(offlineTime)
            }
        }
    }
}