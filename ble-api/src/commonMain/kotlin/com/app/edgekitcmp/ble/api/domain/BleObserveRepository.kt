package com.app.edgekitcmp.ble.api.domain

import kotlinx.coroutines.flow.SharedFlow

enum class ObserveMode { RECONNECT, IDLE, CONNECTED }

interface BleObserveRepository {
    val deviceOnline: SharedFlow<String>

    fun startObserveDevice(address: String, mode: ObserveMode)
    fun stopObserveDevice(address: String? = null)
}