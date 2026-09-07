package com.jetnsync.testeragp9.network_simulator

enum class NetworkProfile(val config : NetworkSimulationConfig){
    GOOD(
        NetworkSimulationConfig(
            latencyMs = 80,
            jitterMs = 30,
            failureRate = 0.01f,
            midwayFailureRate = 0.1f
        )
    ),

    DECENT(
        NetworkSimulationConfig(
            latencyMs = 250,
            jitterMs = 100,
            failureRate = 0.05f,
            offlineTimeMs = 1_000L..3_000L
        )
    ),

    POOR(
        NetworkSimulationConfig(
            latencyMs = 700,
            jitterMs = 300,
            failureRate = 0.2f,
            midwayFailureRate = 0.4f,
            onlineTimeMs = 5_000L..20_000L,
            offlineTimeMs = 3_000L..10_000L
        )
    ),

    VERY_POOR(
        NetworkSimulationConfig(
            latencyMs = 2500,
            jitterMs = 400,
            failureRate = 0.3f,
            midwayFailureRate = 0.6f,
            onlineTimeMs = 5_000L..20_000L,
            offlineTimeMs = 3_000L..10_000L
        )
    ),

    OFFLINE(
        NetworkSimulationConfig(
            latencyMs = 0,
            jitterMs = 0,
            failureRate = 1f
        )
    )
}