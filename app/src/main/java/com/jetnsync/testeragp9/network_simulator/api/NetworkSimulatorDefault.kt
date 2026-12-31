package com.jetnsync.testeragp9.network_simulator.api

import com.jetnsync.testeragp9.network_simulator.api.NetworkSimulator
import com.jetnsync.testeragp9.network_simulator.NetworkSimulatorImpl
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

object NetworkSimulatorDefault {
    /**
     * Uses the IO thread by default
     *
     * If you need a custom one, implement [NetworkSimulator]
     * @author zyzz
     */
    val defaultSimulator by lazy {
        NetworkSimulatorImpl(
            scope = CoroutineScope(Dispatchers.IO + SupervisorJob())
        )
    }
}