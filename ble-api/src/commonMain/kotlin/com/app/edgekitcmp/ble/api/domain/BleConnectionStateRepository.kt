package com.app.edgekitcmp.ble.api.domain

import com.app.edgekitcmp.ble.api.domain.model.BleConnectionState
import kotlinx.coroutines.flow.StateFlow

interface BleConnectionStateRepository {

    /**
     * The current BLE connection state.
     */
    val connectionState: StateFlow<BleConnectionState>
}