package com.jetnsync.testeragp9.network_simulator.worms

import com.jetnsync.testeragp9.network_simulator.util.SimulatorLogger.logW
import okhttp3.MediaType
import okhttp3.ResponseBody
import okio.Buffer
import okio.BufferedSource
import okio.ForwardingSource
import okio.buffer
import java.io.IOException

/**
 * Breaks the connection while [body] is being read.
 *
 * Reading always fails: after [failAfterBytes], or at the end of a body that is shorter than
 * that, which happens when the length was not known while picking the cut point.
 *
 * @author zyzz
 */
class DirtyResponseBody(
    private val failAfterBytes : Long ,
    private val body : ResponseBody
) : ResponseBody() {

    // Created once, so that the bytes read are counted across every call of source().
    private val dirtySource : BufferedSource by lazy {
        object : ForwardingSource(body.source()) {

            private var bytesRead = 0L

            override fun read(
                sink : Buffer ,
                byteCount : Long
            ) : Long {
                val remaining = failAfterBytes - bytesRead
                if (remaining <= 0) {
                    fail()
                }

                val read = super.read(
                    sink ,
                    minOf(byteCount , remaining)
                )
                if (read == -1L) {
                    fail()
                }

                bytesRead += read
                return read
            }

            private fun fail() : Nothing {
                this@DirtyResponseBody.logW {
                    "source : Simulated midway request failure after $bytesRead bytes"
                }
                throw IOException("Connection failed halfway!")
            }
        }.buffer()
    }

    override fun contentLength() : Long = body.contentLength()

    override fun contentType() : MediaType? = body.contentType()

    override fun source() : BufferedSource = dirtySource
}
