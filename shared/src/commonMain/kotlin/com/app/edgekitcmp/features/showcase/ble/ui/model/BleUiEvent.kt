package com.app.edgekitcmp.features.showcase.ble.ui.model

import com.app.edgekitcmp.core.ui.model.event.OneTimeEvent

sealed class BleUiEvent : OneTimeEvent {
    data class OnLaunchIntentSender(val intentSender: Any) : OneTimeEvent
    data class OnConnecting(val address: String) : OneTimeEvent
}