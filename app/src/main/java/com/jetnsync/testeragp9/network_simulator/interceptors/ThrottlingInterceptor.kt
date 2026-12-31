package com.jetnsync.testeragp9.network_simulator.interceptors

import com.jetnsync.testeragp9.network_simulator.api.NetworkSimulator
import com.jetnsync.testeragp9.network_simulator.throttle.BandwidthLimiter
import com.jetnsync.testeragp9.network_simulator.worms.ThrottledRequestBody
import com.jetnsync.testeragp9.network_simulator.worms.ThrottledResponseBody
import com.jetnsync.testeragp9.network_simulator.util.SimulatorLogger.logD
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response

/**
 * Caps the upload and download speed according to the current profile.
 *
 * Register it with `addNetworkInterceptor`, so that the compressed bytes are counted, as they
 * would be on a real link. One instance holds one limiter per direction, so all requests of a
 * client share the speed.
 *
 * @author zyzz
 */
class ThrottlingInterceptor(
    private val networkSimulator : NetworkSimulator
) : Interceptor {

    private val downloadLimiter = BandwidthLimiter()
    private val uploadLimiter = BandwidthLimiter()

    override fun intercept(chain : Interceptor.Chain) : Response {
        val response = chain.proceed(throttleUpload(chain))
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

    private fun throttleUpload(chain : Interceptor.Chain) : Request {
        val request = chain.request()
        val body = request.body ?: return request
        // Duplex bodies are written while the response is read, so they are left alone.
        if (body.isDuplex()) return request

        logD {
            "intercept : Upload capped at ${currentUploadKbps() ?: "unlimited"} kbps"
        }
        return request.newBuilder()
            .method(
                request.method ,
                ThrottledRequestBody(
                    body = body ,
                    limiter = uploadLimiter ,
                    uploadKbps = ::currentUploadKbps ,
                    call = chain.call()
                )
            )
            .build()
    }

    private fun currentUploadKbps() : Int? {
        return networkSimulator.config.value.config.uploadKbps
    }

    private fun currentDownloadKbps() : Int? {
        return networkSimulator.config.value.config.downloadKbps
    }
}