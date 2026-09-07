package com.jetnsync.testeragp9.util

import android.util.Log

private const val loggingEnabled = true

fun Any.logD(msg: () -> String) {
    if (loggingEnabled) {
        val tag = this::class.simpleName ?: "AppLog"
        Log.d(tag , "🐛 ${msg()}")
    }
}