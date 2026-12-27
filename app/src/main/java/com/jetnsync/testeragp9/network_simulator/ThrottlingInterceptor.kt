package com.jetnsync.testeragp9.network_simulator

import com.jetnsync.testeragp9.network_simulator.throttle.BandwidthLimiter
import com.jetnsync.testeragp9.network_simulator.worms.ThrottledResponseBody
import com.jetnsync.testeragp9.util.logD
import okhttp3.Interceptor
import okhttp3.Response

/**
 * Caps the download speed of responses according to the current profile.
 *
 * Register it with `addNetworkInterceptor`, so that the compressed bytes are counted, as they
 * would be on a real link. One instance holds one limiter, so all requests of a client share
 * the speed.
 *
 * @author zyzz
 */
class ThrottlingInterceptor(
    private val networkSimulator : NetworkSimulator
) : Interceptor {

    private val downloadLimiter = BandwidthLimiter()

    override fun intercept(chain : Interceptor.Chain) : Response {
        val response = chain.proceed(chain.request())
        val body = response.body ?: return response

        logD {
            "intercept : Download capped at ${currentDownloadKbps() ?: "unlimited"} kbps"
        }
        return response.newBuilder()
            .body(
                ThrottledResponseBody(
                    body = body ,
                    limiter = downloadLimiter ,
                    downloadKbps = ::currentDownloadKbps ,
                    call = chain.call()
                )
            )
            .build()
    }

    private fun currentDownloadKbps() : Int? {
        return networkSimulator.config.value.config.downloadKbps
    }
}
