package com.app.edgekitcmp.ble.api.domain

import com.app.edgekitcmp.ble.api.domain.model.BleCharacteristic
import kotlinx.coroutines.flow.Flow

interface BleNotificationRepository {

    /**
     * Observe notifications for a specific characteristic.
     */
    fun observeNotifications(target: BleCharacteristic): Flow<ByteArray>
}