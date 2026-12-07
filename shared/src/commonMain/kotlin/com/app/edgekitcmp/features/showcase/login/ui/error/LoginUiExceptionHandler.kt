package com.app.edgekitcmp.features.showcase.login.ui.error

import com.app.edgekitcmp.core.analytics.AnalyticsTracker
import com.app.edgekitcmp.core.ui.error.BaseUiExceptionHandler
import com.app.edgekitcmp.core.ui.model.event.OneTimeEvent

class LoginUiExceptionHandler(analyticsTracker: AnalyticsTracker) :
    BaseUiExceptionHandler(analyticsTracker) {

    override fun evaluateException(e: Throwable): OneTimeEvent? = null
}