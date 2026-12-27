package com.jetnsync.testeragp9.util

import android.util.Log
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

private const val loggingEnabled = true

fun Any.logD(msg: () -> String) {
    if (loggingEnabled) {
        val tag = this::class.simpleName ?: "AppLog"
        Log.d(tag , "🐛 ${msg()}")
    }
}

@Composable
fun VerticalSpace(
    height : Dp = 20.dp
) {
    Spacer(Modifier.height(height))
}