package com.app.edgekitcmp.ble.api.domain

import com.app.edgekitcmp.ble.api.domain.model.BleCommand

interface BleCommandRepository {

    /**
     * Send a command to the connected device.
     */
    suspend fun <T> sendCommand(command: BleCommand<T>) : T
}