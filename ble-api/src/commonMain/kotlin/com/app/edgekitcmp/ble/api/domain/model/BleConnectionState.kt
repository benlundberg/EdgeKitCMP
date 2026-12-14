package com.app.edgekitcmp.ble.api.domain.model

sealed class BleConnectionState {
    data object TurnedOn : BleConnectionState()
    data object TurnedOff : BleConnectionState()
    data class Disconnected(val reason: Throwable? = null) : BleConnectionState()
    data class Connecting(val address: String) : BleConnectionState()
    data class Connected(val device: BleDevice) : BleConnectionState()
    data class LostConnection(val reason: Throwable) : BleConnectionState()
    data class Bonding(val device: BleDevice) : BleConnectionState()
    data class Bonded(val device: BleDevice) : BleConnectionState()
}