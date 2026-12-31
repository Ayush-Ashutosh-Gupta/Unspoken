package com.example.data.ai

import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.ConcurrentHashMap

/**
 * Tracks whether each route is currently busy/failed, so it gets skipped
 * for the next request. Thread-safe with atomic boolean per route.
 */
class AtomicBusyTracker {
    private val busy = ConcurrentHashMap<String, AtomicBoolean>()

    /** Mark the current route as busy (skip it for the next request). */
    fun markBusy(route: String) {
        busy[route] = AtomicBoolean(true)
    }

    /** Reset busy state for the next route attempt. */
    fun release(route: String) {
        busy[route] = AtomicBoolean(false)
    }

    /** Returns true if the route is currently marked busy. */
    fun isBusy(route: String): Boolean {
        return busy[route]?.get() ?: false
    }
}