package com.jetnsync.testeragp9.network_simulator.throttle

// Kilobits are decimal: 1 kbps is 1,000 bits per second.
private const val BITS_PER_BYTE = 8L
private const val NANOS_PER_SECOND = 1_000_000_000L
private const val BITS_PER_KILOBIT = 1_000L
private const val NANOS_PER_MILLI = 1_000_000L

/**
 * Paces one direction of a simulated link that all requests share.
 *
 * Works like a queue for the line: every chunk is booked after the chunks already booked, so
 * concurrent transfers split the speed. It only computes the wait and never sleeps, which lets
 * the caller decide how to wait and stay cancellable. Safe to call from several threads.
 *
 * Time booked by a transfer that is cancelled afterwards is not given back, so keep chunks small.
 *
 * Shares the bw between multiple requests
 *
 * @param nanoTime monotonic clock, replaceable to control time.
 *
 * @author zyzz
 */
class BandwidthLimiter(
    private val nanoTime : () -> Long = System::nanoTime
) {
    private var lineFreeAtNanos = nanoTime()

    /**
     * Books the line for a chunk.
     *
     * @param byteCount size of the chunk.
     * @param kbps current speed cap, null for unlimited. Passed on every call so that
     * a profile switch affects transfers already running.
     * @return milliseconds to wait before the chunk counts as transferred.
     */
    @Synchronized
    fun reserve(
        byteCount : Long ,
        kbps : Int?
    ) : Long {
        val now = nanoTime()
        if (kbps == null || kbps <= 0) {
            // Drops the backlog of the previous speed.
            lineFreeAtNanos = now
            return 0L
        }

        // Subtracting keeps the comparison correct even if the clock value overflows.
        val startNanos = if (lineFreeAtNanos - now > 0) {
            lineFreeAtNanos
        } else {
            now
        }
        val transferNanos =
            byteCount * BITS_PER_BYTE * NANOS_PER_SECOND / (kbps * BITS_PER_KILOBIT)
        lineFreeAtNanos = startNanos + transferNanos

        // Rounded UP so a small chunk is never free.
        return (lineFreeAtNanos - now + NANOS_PER_MILLI - 1) / NANOS_PER_MILLI
    }
}
