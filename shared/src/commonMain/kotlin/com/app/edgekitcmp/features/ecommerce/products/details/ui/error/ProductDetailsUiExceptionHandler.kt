package com.app.edgekitcmp.features.ecommerce.products.details.ui.error

import com.app.edgekitcmp.core.analytics.AnalyticsTracker
import com.app.edgekitcmp.core.ui.error.BaseUiExceptionHandler
import com.app.edgekitcmp.core.ui.model.event.OneTimeEvent

class ProductDetailsUiExceptionHandler(analyticsTracker: AnalyticsTracker) : BaseUiExceptionHandler(analyticsTracker) {
    override fun evaluateException(e: Throwable): OneTimeEvent? {
        return null
    }
}