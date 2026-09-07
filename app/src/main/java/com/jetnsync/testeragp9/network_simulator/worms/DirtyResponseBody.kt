package com.jetnsync.testeragp9.network_simulator.worms

import com.jetnsync.testeragp9.util.logD
import okhttp3.MediaType
import okhttp3.Response
import okhttp3.ResponseBody
import okio.Buffer
import okio.BufferedSource
import okio.ForwardingSource
import java.io.IOException
import okio.buffer

class DirtyResponseBody(
    private val failAfterBytes : Long,
    private val body : ResponseBody
) : ResponseBody(){
    override fun contentLength(): Long {
        return body.contentLength()
    }

    override fun contentType(): MediaType? {
        return body.contentType()
    }

    override fun source(): BufferedSource {
        val source = body.source()

        return object : ForwardingSource(source) {

            private var bytesRead = 0L

            override fun read(
                sink: Buffer ,
                byteCount: Long
            ): Long {

                if (bytesRead >= failAfterBytes) {
                    this@DirtyResponseBody.logD {
                        "source : Simulated midway request failure"
                    }
                    throw IOException(
                        "Connection failed halfway!"
                    )
                }

                val remaining = failAfterBytes - bytesRead

                val read = super.read(
                    sink,
                    minOf(byteCount, remaining)
                )

                if (read > 0) {
                    bytesRead += read
                }

                return read
            }
        }.buffer()
    }
}