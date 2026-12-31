package com.jetnsync.testeragp9.network_simulator

/**
 * @param latencyMs req duration
 * @param jitterMs +- in latency
 * @param failureRate req failure
 * @param onlineTimeMs
 * @param offlineTimeMs
 * @param downloadKbps download speed cap in kilobits per second, null for unlimited
 * @param uploadKbps upload speed cap in kilobits per second, null for unlimited
 *
 * @author zyzz
*/
data class NetworkSimulationConfig(
    val latencyMs : Long = 0,
    val jitterMs : Long = 0,
    val failureRate : Float = 0f,
    val midwayFailureRate : Float = 0f,
    val lostResponseRate : Float = 0f,
    val onlineTimeMs : LongRange? = null,
    val offlineTimeMs : LongRange? = null,
    val downloadKbps : Int? = null,
    val uploadKbps : Int? = null,
    val enabled : Boolean = false
)