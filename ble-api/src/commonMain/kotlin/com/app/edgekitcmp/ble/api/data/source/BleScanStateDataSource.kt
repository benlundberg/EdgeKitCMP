package com.app.edgekitcmp.ble.api.data.source

import com.app.edgekitcmp.ble.api.domain.model.BleScanState
import kotlinx.coroutines.flow.StateFlow

interface BleScanStateDataSource {
    val scanState: StateFlow<BleScanState>
    fun setScanState(state: BleScanState)
}