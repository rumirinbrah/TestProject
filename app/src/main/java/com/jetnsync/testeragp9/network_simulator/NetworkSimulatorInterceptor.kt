package com.jetnsync.testeragp9.network_simulator

import com.jetnsync.testeragp9.network_simulator.worms.DirtyResponseBody
import com.jetnsync.testeragp9.util.logD
import okhttp3.Interceptor
import okhttp3.Response
import okio.IOException
import java.net.SocketTimeoutException
import kotlin.random.Random

class NetworkSimulatorInterceptor(
    private val networkSimulator: NetworkSimulator
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val config = networkSimulator.config.value.config

        //======== OFFLINE =======
        if (!networkSimulator.isOnline.value) {
            logD {
                "intercept : Device offline"
            }
            throw IOException("Simulated network unavailable")
        }

        //======== FAILURE =======
        if (Random.nextFloat() < config.failureRate) {
            logD {
                "intercept : Request failed"
            }
            throw IOException("Simulated network failure")
        }
        //======== JITTER =======
        val jitterMs = if (config.jitterMs > 0) {
            Random.nextLong(-config.jitterMs , config.jitterMs)
        } else {
            0L
        }
        val delayMs = (config.latencyMs + jitterMs).coerceAtLeast(0)

        //======== TIMEOUT =======
        val timeoutMs = chain.readTimeoutMillis()
        if (timeoutMs in 1..<delayMs) {
            logD {
                "intercept : Request will time out after $timeoutMs ms"
            }
            sleepWithCancellationGuard(chain, timeoutMs.toLong())
            throw SocketTimeoutException("Simulated timeout")
        }

        if (delayMs > 0) {
            logD {
                "intercept : Thread going asleep for $delayMs ms..."
            }
            sleepWithCancellationGuard(chain,delayMs)
        }
        logD {
            "intercept : Proceeding with request"
        }

        //======== FAILURE =======
        val shouldFail = Random.nextFloat() < config.midwayFailureRate
        return if (shouldFail) {
            logD {
                "intercept : Request will fail"
            }
            val response = chain.proceed(chain.request())
            response.newBuilder()
                .body(
                    DirtyResponseBody(
                        failAfterBytes = 20L ,
                        body = response.body!!
                    )
                )
                .build()
        } else {
            logD {
                "intercept : Request will not fail"
            }
            chain.proceed(chain.request())
        }

    }
}

/**
 * Consume the delay while ensuring cancellations are handled
 * @author zyzz
*/
private fun sleepWithCancellationGuard(
    chain: Interceptor.Chain ,
    delayMs: Long
) {
    var remainingMs = delayMs
    while(remainingMs>0){
        if(chain.call().isCanceled()){
            throw IOException("Network call has been cancelled")
        }
        val toConsumeMs= minOf(remainingMs,100)
        Thread.sleep(toConsumeMs)
        remainingMs -= toConsumeMs
    }
}

