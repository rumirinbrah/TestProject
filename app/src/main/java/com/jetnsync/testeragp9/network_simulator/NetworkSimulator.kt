package com.jetnsync.testeragp9.network_simulator

import kotlinx.coroutines.flow.StateFlow

interface NetworkSimulator {

    val isOnline : StateFlow<Boolean>
    val config : StateFlow<NetworkProfile>

    fun updateProfile(profile: NetworkProfile)

}