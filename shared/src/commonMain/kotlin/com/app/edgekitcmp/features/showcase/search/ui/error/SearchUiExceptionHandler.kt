package com.app.edgekitcmp.features.showcase.search.ui.error

import com.app.edgekitcmp.core.analytics.AnalyticsTracker
import com.app.edgekitcmp.core.ui.error.BaseUiExceptionHandler
import com.app.edgekitcmp.core.ui.model.event.BaseEvent
import com.app.edgekitcmp.core.ui.model.event.OneTimeEvent
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.features.showcase.search.domain.error.SearchProductException

class SearchUiExceptionHandler(analyticsTracker: AnalyticsTracker) :
    BaseUiExceptionHandler(analyticsTracker) {
    override fun evaluateException(e: Throwable): OneTimeEvent? {
        return if (e is SearchProductException) {
            BaseEvent.ShowError(UiText.Plain("Search error. Please try again."))
        } else null
    }
}