package com.jetnsync.testeragp9.network_simulator

/**
 * @param latencyMs req duration
 * @param jitterMs +- in latency
 * @param failureRate req failure
 * @param onlineTimeMs
 * @param offlineTimeMs
 *
 * @author zyzz
*/
data class NetworkSimulationConfig(
    val latencyMs : Long = 0,
    val jitterMs : Long = 0,
    val failureRate : Float = 0f,
    val midwayFailureRate : Float = 0f,
    val onlineTimeMs : LongRange? = null,
    val offlineTimeMs : LongRange? = null,
    val enabled : Boolean = false
)