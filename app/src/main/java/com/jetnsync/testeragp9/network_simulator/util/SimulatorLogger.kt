package com.jetnsync.testeragp9.network_simulator.util

import android.util.Log

private const val FALLBACK_TAG = "NetworkSimulatorLogger"

/**
 * ##### Logcat logger that marks each level with an icon.
 *
 * Each line is tagged with the caller's `tag`, else the calling class name, else a default tag.
 * Messages are lambdas, so nothing is built while logging is off.
 * Import the functions directly: `import com.jetnsync.testeragp9.network_simulator.util.SimulatorLogger.logD`.
 *
 * @author zyzz
 */
object SimulatorLogger {

    /**
     * Turns every level on or off. A host app can set it to false for its release builds.
     * */
    var isEnabled : Boolean = true

    fun Any.logV(
        tag : String? = null ,
        msg : () -> String
    ) {
        log(Log.VERBOSE , "🔍" , tag , msg)
    }

    fun Any.logD(
        tag : String? = null ,
        msg : () -> String
    ) {
        log(Log.DEBUG , "🐛" , tag , msg)
    }

    fun Any.logI(
        tag : String? = null ,
        msg : () -> String
    ) {
        log(Log.INFO , "ℹ️" , tag , msg)
    }

    fun Any.logW(
        tag : String? = null ,
        msg : () -> String
    ) {
        log(Log.WARN , "⚠️" , tag , msg)
    }

    /**
     * @param throwable its stack trace is added below the message.
     */
    fun Any.logE(
        throwable : Throwable? = null ,
        tag : String? = null ,
        msg : () -> String
    ) {
        log(Log.ERROR , "❌" , tag , msg , throwable)
    }

    private fun Any.log(
        priority : Int ,
        icon : String ,
        tag : String? ,
        msg : () -> String ,
        throwable : Throwable? = null
    ) {
        if (!isEnabled) {
            return
        }

        val trace = throwable?.let { "\n" + Log.getStackTraceString(it) }.orEmpty()
        Log.println(priority , resolveTag(tag) , "$icon ${msg()}$trace")
    }

    // Anonymous classes have no simple name, hence the last fallback.
    private fun Any.resolveTag(tag : String?) : String {
        return tag ?: this::class.simpleName ?: FALLBACK_TAG
    }
}
