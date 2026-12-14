package com.app.edgekitcmp.ble.api.domain.model

data class BleDevice(
    val address: String,
    val name: String?,
    val isConnected: Boolean = false
)