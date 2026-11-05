package com.app.edgekitcmp.core.ui.error

import com.app.edgekitcmp.core.analytics.AnalyticsTracker
import com.app.edgekitcmp.core.ui.model.event.OneTimeEvent

abstract class BaseUiExceptionHandler(private val analyticsTracker: AnalyticsTracker) {

    fun handleException(e: Throwable): OneTimeEvent? {
        trackException(e)

        return evaluateException(e)
    }

    protected abstract fun evaluateException(e: Throwable): OneTimeEvent?

    protected fun trackException(e: Throwable) {
        analyticsTracker.trackException(e)
    }
}