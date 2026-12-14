package com.app.edgekitcmp.features.showcase.ble.scanning.ui.error

import com.app.edgekitcmp.core.analytics.AnalyticsTracker
import com.app.edgekitcmp.core.ui.component.snackbar.SnackBarType
import com.app.edgekitcmp.core.ui.error.BaseUiExceptionHandler
import com.app.edgekitcmp.core.ui.model.event.BaseEvent
import com.app.edgekitcmp.core.ui.model.event.OneTimeEvent
import com.app.edgekitcmp.core.ui.model.text.UiText

class ScanningUiExceptionHandler(analyticsTracker: AnalyticsTracker) : BaseUiExceptionHandler(
    analyticsTracker
) {
    override fun evaluateException(e: Throwable): OneTimeEvent {
        return BaseEvent.ShowError(message = UiText.Plain("Scanning for device failed"))
    }
}