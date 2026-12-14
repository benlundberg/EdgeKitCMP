package com.app.edgekitcmp.features.showcase.ble.scanning.ui.model

import com.app.edgekitcmp.ble.api.domain.model.BleDevice
import com.app.edgekitcmp.core.ui.model.ViewState

data class ScanningUiState(
    val isScanning: Boolean = false,
    val discoveredDevices: List<BleDevice> = emptyList(),
    val canCancel: Boolean = true
) : ViewState