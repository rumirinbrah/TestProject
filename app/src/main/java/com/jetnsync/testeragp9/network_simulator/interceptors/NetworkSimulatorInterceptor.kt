package com.jetnsync.testeragp9.network_simulator.interceptors

import com.jetnsync.testeragp9.network_simulator.api.NetworkSimulator
import com.jetnsync.testeragp9.network_simulator.util.sleepWithCancellationGuard
import com.jetnsync.testeragp9.network_simulator.worms.DirtyResponseBody
import com.jetnsync.testeragp9.network_simulator.util.SimulatorLogger.logD
import com.jetnsync.testeragp9.network_simulator.util.SimulatorLogger.logV
import com.jetnsync.testeragp9.network_simulator.util.SimulatorLogger.logW
import okhttp3.Interceptor
import okhttp3.Response
import java.net.SocketTimeoutException
import kotlin.random.Random

class NetworkSimulatorInterceptor(
    private val networkSimulator: NetworkSimulator
) : Interceptor {

    private val UNKNOWN_CONTENT_LENGTH_CUTOFF = 32_768L

    override fun intercept(chain: Interceptor.Chain): Response {
        val config = networkSimulator.config.value.config

        //======== OFFLINE =======
        if (!networkSimulator.isOnline.value) {
            logW {
                "intercept : Device offline"
            }
            throw okio.IOException("Simulated network unavailable")
        }

        //======== FAILURE =======
        if (Random.Default.nextFloat() < config.failureRate) {
            logW {
                "intercept : Request failed"
            }
            throw okio.IOException("Simulated network failure")
        }
        //======== JITTER =======
        val jitterMs = if (config.jitterMs > 0) {
            Random.Default.nextLong(-config.jitterMs , config.jitterMs)
        } else {
            0L
        }
        val delayMs = (config.latencyMs + jitterMs).coerceAtLeast(0)

        //======== TIMEOUT =======
        val timeoutMs = chain.readTimeoutMillis()
        if (timeoutMs in 1..<delayMs) {
            logW {
                "intercept : Request will time out after $timeoutMs ms"
            }
            sleepWithCancellationGuard(chain.call() , timeoutMs.toLong())
            throw SocketTimeoutException("Simulated timeout")
        }

        if (delayMs > 0) {
            logD {
                "intercept : Thread going asleep for $delayMs ms..."
            }
            sleepWithCancellationGuard(chain.call() , delayMs)
        }
        logV {
            "intercept : Proceeding with request"
        }

        //======== LOST RESPONSE =======
        if (Random.Default.nextFloat() < config.lostResponseRate) {
            logW {
                "intercept : Response will be lost"
            }
            // Sent for real, so the server does the work but the app never learns the outcome.
            chain.proceed(chain.request()).close()
            sleepWithCancellationGuard(chain.call() , timeoutMs.toLong())
            throw SocketTimeoutException("Simulated lost response")
        }

        //======== MIDWAY FAILURE =======
        val shouldFail = Random.Default.nextFloat() < config.midwayFailureRate
        return if (shouldFail) {
            logW {
                "intercept : Request will fail"
            }
            val response = chain.proceed(chain.request())
            // TODO do we need null checks here?
            response.newBuilder()
                .body(
                    DirtyResponseBody(
                        failAfterBytes = randomCutoffPoint(response.body!!.contentLength()) ,
                        body = response.body!!
                    )
                )
                .build()
        } else {
            logV {
                "intercept : Request will not fail"
            }
            chain.proceed(chain.request())
        }

    }

    private fun randomCutoffPoint(contentLength : Long) : Long{
        return Random.nextLong(
            if(contentLength>0){
                contentLength
            }else{
                UNKNOWN_CONTENT_LENGTH_CUTOFF
            }
        )
    }
}