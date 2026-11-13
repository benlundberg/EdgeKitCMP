package com.app.edgekitcmp.core.ui.error

import com.app.edgekitcmp.core.analytics.AnalyticsTracker
import com.app.edgekitcmp.core.ui.model.event.OneTimeEvent

/**
 * Base abstract class for handling and evaluating exceptions in the UI layer.
 *
 * It centralizes exception handling by automatically logging exceptions to an [AnalyticsTracker]
 * and delegating feature-specific error resolution to [evaluateException] to produce a UI [OneTimeEvent].
 *
 * @property analyticsTracker Tracker used to log tracked exceptions for analytics or error reporting.
 */
abstract class BaseUiExceptionHandler(private val analyticsTracker: AnalyticsTracker) {

    /**
     * Handles an incoming exception by first logging it via [analyticsTracker]
     * and then evaluating it to generate an optional [OneTimeEvent] (e.g., showing a snackbar).
     *
     * @param e The exception/throwable to be handled.
     * @return A [OneTimeEvent] representing the UI action to take, or `null` if no event should be emitted.
     */
    fun handleException(e: Throwable): OneTimeEvent? {
        trackException(e)

        return evaluateException(e)
    }

    /**
     * Evaluates a specific exception and maps it into a corresponding [OneTimeEvent] (such as displaying an error message).
     *
     * Subclasses must implement this method to handle feature-specific exception mapping.
     *
     * @param e The exception/throwable to evaluate.
     * @return A [OneTimeEvent] to be emitted to the UI, or `null` if the exception requires no UI response.
     */
    protected abstract fun evaluateException(e: Throwable): OneTimeEvent?

    /**
     * Tracks the provided exception using the configured [AnalyticsTracker].
     *
     * @param e The exception/throwable to track.
     */
    private fun trackException(e: Throwable) {
        analyticsTracker.trackException(e)
    }
}