package com.jetnsync.testeragp9.network_simulator.worms

import com.jetnsync.testeragp9.network_simulator.util.sleepWithCancellationGuard
import com.jetnsync.testeragp9.network_simulator.throttle.BandwidthLimiter
import okhttp3.Call
import okhttp3.MediaType
import okhttp3.RequestBody
import okio.Buffer
import okio.BufferedSink
import okio.ForwardingSink
import okio.buffer

// Small enough for transfers to take turns and for progress to move smoothly on slow profiles.
private const val MAX_CHUNK_BYTES = 2_048L

/**
 * Sends the bytes of [body] no faster than the simulated upload speed.
 *
 * @param limiter shared by all uploads so that they split the speed.
 * @param uploadKbps read for every chunk, so a profile switch affects running uploads.
 * @param call checked while waiting, so a cancelled request stops early.
 *
 * @author zyzz
 */
class ThrottledRequestBody(
    private val body : RequestBody ,
    private val limiter : BandwidthLimiter ,
    private val uploadKbps : () -> Int? ,
    private val call : Call
) : RequestBody() {

    override fun contentType() : MediaType? = body.contentType()

    override fun contentLength() : Long = body.contentLength()

    // Forwarded so that OkHttp does not resend a body that can only be written once.
    override fun isOneShot() : Boolean = body.isOneShot()

    override fun isDuplex() : Boolean = body.isDuplex()

    override fun writeTo(sink : BufferedSink) {
        val throttledSink = object : ForwardingSink(sink) {
            override fun write(
                source : Buffer ,
                byteCount : Long
            ) {
                var remaining = byteCount
                while (remaining > 0) {
                    val chunk = minOf(remaining , MAX_CHUNK_BYTES)
                    sleepWithCancellationGuard(
                        call = call ,
                        delayMs = limiter.reserve(
                            byteCount = chunk ,
                            kbps = uploadKbps()
                        )
                    )
                    super.write(source , chunk)
                    // Pushed out now, otherwise the chunks pile up and leave in one burst.
                    flush()
                    remaining -= chunk
                }
            }
        }.buffer()

        body.writeTo(throttledSink)
        // Not closed: the underlying sink belongs to OkHttp.
        throttledSink.flush()
    }
}
