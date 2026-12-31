package com.jetnsync.testeragp9.network_simulator

/**
 * Preset network conditions.
 *
 * Latency is added on top of the real request time. The values are tuned for app testing,
 * not measured from a particular carrier.
 *
 * @author zyzz
 */
enum class NetworkProfile(val config : NetworkSimulationConfig){
    /** Healthy Wi-Fi or 4G: failures are rare and the connection never drops. */
    GOOD(
        NetworkSimulationConfig(
            latencyMs = 80 ,
            jitterMs = 30 ,
            failureRate = 0.002f ,
            midwayFailureRate = 0.001f,
            lostResponseRate = 0.001f
        )
    ) ,

    /** Moderate 3G: noticeable delay with an occasional short drop. */
    DECENT(
        NetworkSimulationConfig(
            latencyMs = 250 ,
            jitterMs = 100 ,
            failureRate = 0.01f ,
            midwayFailureRate = 0.005f ,
            onlineTimeMs = 60_000L..180_000L ,
            offlineTimeMs = 1_000L..3_000L ,
            downloadKbps = 1_600 ,
            uploadKbps = 750,
            lostResponseRate = 0.01f
        )
    ) ,

    /** Unstable 2G: slow, uneven, and drops every minute or so. */
    POOR(
        NetworkSimulationConfig(
            latencyMs = 800 ,
            jitterMs = 400 ,
            failureRate = 0.03f ,
            midwayFailureRate = 0.03f ,
            onlineTimeMs = 45_000L..120_000L ,
            offlineTimeMs = 2_000L..8_000L ,
            downloadKbps = 240 ,
            uploadKbps = 120,
            lostResponseRate = 0.03f
        )
    ) ,

    /** Barely usable signal: long waits, frequent failures and regular drops. */
    VERY_POOR(
        NetworkSimulationConfig(
            latencyMs = 2_000 ,
            jitterMs = 1_000 ,
            failureRate = 0.1f ,
            midwayFailureRate = 0.1f ,
            onlineTimeMs = 20_000L..45_000L ,
            offlineTimeMs = 3_000L..10_000L ,
            downloadKbps = 50 ,
            uploadKbps = 25,
            lostResponseRate = 0.08f
        )
    ) ,

    /** No connection at all. A failure rate of 1 is what marks a profile as offline. */
    OFFLINE(
        NetworkSimulationConfig(
            latencyMs = 0 ,
            jitterMs = 0 ,
            failureRate = 1f
        )
    )
}
