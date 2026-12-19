package com.jetnsync.testeragp9.ultra_ship.api

import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier

class UltraShipState(
    debug : Boolean
) {
    var debugMode : Boolean = debug
        private set

    companion object {
        val saver: Saver<UltraShipState , Boolean> = Saver(
            save = { it.debugMode },
            restore = { UltraShipState(it) }
        )
    }
}

@Composable
fun rememberUltraShipState(
    debugMode : Boolean = false
) : UltraShipState{
    return rememberSaveable(saver = UltraShipState.saver) {
        UltraShipState(debugMode)
    }
}