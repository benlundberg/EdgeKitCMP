package com.app.edgekitcmp.ble.api.domain

import kotlinx.coroutines.flow.StateFlow

interface BleConnectionRepository {

    /**
     * Returns the current MTU size of the connected device.
     */
    val currentMtuSize: StateFlow<Int>

    /**
     * Connect to a device with the given [address].
     */
    suspend fun connectToDevice(address: String)

    /**
     * Disconnect from the currently connected device.
     */
    suspend fun disconnect()
}