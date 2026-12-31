package com.jetnsync.testeragp9.network_simulator.util

import okhttp3.Call
import java.io.IOException

private const val SLICE_MS = 100L

/**
 * Consume the delay while ensuring cancellations are handled
 *
 * @throws IOException if [call] is cancelled before the delay is over.
 *
 * @author zyzz
 */
internal fun sleepWithCancellationGuard(
    call : Call ,
    delayMs : Long
) {
    var remainingMs = delayMs
    while (remainingMs > 0) {
        if (call.isCanceled()) {
            throw IOException("Network call has been cancelled")
        }
        val toConsumeMs = minOf(remainingMs , SLICE_MS)
        Thread.sleep(toConsumeMs)
        remainingMs -= toConsumeMs
    }
}
