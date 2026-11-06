package com.app.edgekitcmp.ble.api.domain

import com.app.edgekitcmp.ble.api.domain.model.BleScanResult
import com.app.edgekitcmp.ble.api.domain.model.BleScanSettings
import kotlinx.coroutines.flow.Flow

interface BleScanRepository {
    fun scan(scanSettings: BleScanSettings = BleScanSettings()): Flow<BleScanResult>
}