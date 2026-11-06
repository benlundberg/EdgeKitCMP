package com.app.edgekitcmp.ble.api.data.source

import com.app.edgekitcmp.ble.api.domain.model.BleConnectionState
import kotlinx.coroutines.flow.StateFlow

/**
 * A data source for the current BLE connection state.
 */
interface BleConnectionStateDataSource {

    /**
     * The current BLE connection state.
     */
    val connectionState: StateFlow<BleConnectionState>

    /**
     * Sets the current BLE connection state.
     */
    fun setConnectionState(state: BleConnectionState)
}