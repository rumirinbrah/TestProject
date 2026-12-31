package com.jetnsync.testeragp9.network_simulator.worms

import com.jetnsync.testeragp9.network_simulator.util.sleepWithCancellationGuard
import com.jetnsync.testeragp9.network_simulator.throttle.BandwidthLimiter
import okhttp3.Call
import okhttp3.MediaType
import okhttp3.ResponseBody
import okio.Buffer
import okio.BufferedSource
import okio.ForwardingSource
import okio.buffer

// Small enough for transfers to take turns and for progress to move smoothly on slow profiles.
// TODO perhaps allow the user to provide this as per need?
private const val MAX_CHUNK_BYTES = 2_048L

/**
 * Hands over the bytes of [body] no faster than the simulated download speed.
 *
 * The real transfer is not slowed directly; the reader is made to wait after every chunk.
 *
 * @param limiter shared by all downloads so that they split the speed.
 * @param downloadKbps read for every chunk, so a profile switch affects running downloads.
 * @param call checked while waiting, so a cancelled request stops early.
 *
 * @author zyzz
 */
class ThrottledResponseBody(
    private val body : ResponseBody ,
    private val limiter : BandwidthLimiter ,
    private val downloadKbps : () -> Int? ,
    private val call : Call
) : ResponseBody() {

    // created once, source() must return the same buffered instance every time.
    private val throttledSource : BufferedSource by lazy {
        object : ForwardingSource(body.source()) {
            override fun read(
                sink : Buffer ,
                byteCount : Long
            ) : Long {
                val read = super.read(
                    sink ,
                    minOf(byteCount , MAX_CHUNK_BYTES)
                )
                // delay until we have simulated the bw throttle
                // read would be -1 if we are at the end
                if (read > 0) {
                    sleepWithCancellationGuard(
                        call = call ,
                        delayMs = limiter.reserve(
                            byteCount = read ,
                            kbps = downloadKbps()
                        )
                    )
                }
                return read
            }
        }.buffer()
    }

    override fun contentLength() : Long = body.contentLength()

    override fun contentType() : MediaType? = body.contentType()

    override fun source() : BufferedSource = throttledSource
}
