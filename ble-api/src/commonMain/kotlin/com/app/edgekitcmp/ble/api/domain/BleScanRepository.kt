package com.app.edgekitcmp.ble.api.domain

import com.app.edgekitcmp.ble.api.domain.model.BleScanResult
import com.app.edgekitcmp.ble.api.domain.model.BleScanSettings
import com.app.edgekitcmp.ble.api.domain.model.BleScanState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface BleScanRepository {

    /**
     * Scan for BLE devices.
     */
    fun scan(scanSettings: BleScanSettings = BleScanSettings()): Flow<BleScanResult>

    fun setState(state: BleScanState)
    val scanState: StateFlow<BleScanState>
}