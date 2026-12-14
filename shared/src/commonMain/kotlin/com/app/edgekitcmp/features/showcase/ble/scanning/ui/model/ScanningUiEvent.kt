package com.app.edgekitcmp.features.showcase.ble.scanning.ui.model

import com.app.edgekitcmp.core.ui.model.event.OneTimeEvent

sealed class ScanningUiEvent : OneTimeEvent {
    object LocationDisabled : ScanningUiEvent()
}