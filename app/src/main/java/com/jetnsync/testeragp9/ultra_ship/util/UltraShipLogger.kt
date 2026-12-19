package com.jetnsync.testeragp9.ultra_ship.util

import android.util.Log

object UltraShipLogger {
    const val BUTTON_LOG_ENABLED = true
    const val TEXT_LOG_ENABLED = true
    const val COLUMN_LOG_ENABLED = true

    fun logButton(
        level: LogLevel = LogLevel.D ,
        tag: String? = null ,
        msg: () -> String
    ) {
        if (BUTTON_LOG_ENABLED) {
            log(level , tag , msg)
        }
    }

    fun logText(
        level: LogLevel = LogLevel.D ,
        tag: String? = null ,
        msg: () -> String
    ) {
        if (TEXT_LOG_ENABLED) {
            log(level , tag , msg)
        }
    }

    fun logColumn(
        level: LogLevel = LogLevel.D ,
        tag: String? = null ,
        msg: () -> String
    ) {
        if (COLUMN_LOG_ENABLED) {
            log(level , tag , msg)
        }
    }

    private fun log(
        level: LogLevel ,
        tag: String? ,
        msg: () -> String
    ) {
        val logTag = tag ?: "UltraShip"
        when (level) {
            LogLevel.D -> {
                Log.d(logTag , msg())
            }

            LogLevel.I -> {
                Log.i(logTag , msg())
            }

            LogLevel.W -> {
                Log.w(logTag , msg())
            }

            LogLevel.E -> {
                Log.e(logTag , msg())
            }
        }
    }
}

enum class LogLevel {
    D ,
    I ,
    W ,
    E
}