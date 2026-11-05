package com.app.edgekitcmp.features.ecommerce.products.ui.error

import com.app.edgekitcmp.core.analytics.AnalyticsTracker
import com.app.edgekitcmp.core.ui.error.BaseUiExceptionHandler
import com.app.edgekitcmp.core.ui.model.event.BaseEvent
import com.app.edgekitcmp.core.ui.model.event.OneTimeEvent
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.features.ecommerce.products.domain.error.GetProductsException

class ProductsUiExceptionHandler(analyticsTracker: AnalyticsTracker) : BaseUiExceptionHandler(analyticsTracker) {

    override fun evaluateException(e: Throwable): OneTimeEvent? {
        return if (e is GetProductsException) {
            BaseEvent.ShowError(UiText.Plain("Could not fetch products"))
        } else {
            BaseEvent.ShowError(UiText.Plain("Something unexpected happened. Please try again."))
        }
    }
}