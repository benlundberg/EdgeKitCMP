package com.app.edgekitcmp.features.ble.ui.model

import com.app.edgekitcmp.core.ui.model.event.OneTimeEvent

sealed class BleUiEvent : OneTimeEvent {
    data class OnLaunchIntentSender(val intentSender: Any) : OneTimeEvent
}