package com.app.edgekitcmp.ble.api.domain.model

sealed class BleConnectionState {
    data object TurnedOn : BleConnectionState()
    data object TurnedOff : BleConnectionState()
    data class Disconnected(val reason: Throwable? = null) : BleConnectionState()
    data object Connecting : BleConnectionState()
    data class Connected(val device: BleDevice) : BleConnectionState()
    data class LostConnection(val reason: Throwable) : BleConnectionState()
}