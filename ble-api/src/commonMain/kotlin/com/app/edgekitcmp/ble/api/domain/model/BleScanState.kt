package com.app.edgekitcmp.ble.api.domain.model

sealed class BleScanState {
    object Idle : BleScanState()
    object Scanning : BleScanState()
}