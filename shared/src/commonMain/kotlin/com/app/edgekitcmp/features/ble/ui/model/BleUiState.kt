package com.app.edgekitcmp.features.ble.ui.model

import com.app.edgekitcmp.ble.api.domain.model.BleConnectionState
import com.app.edgekitcmp.ble.api.domain.model.BleDevice
import com.app.edgekitcmp.core.ui.model.ViewState

data class BleUiState(
    val isScanning: Boolean = false,
    val connectedDevice: BleDevice? = null,
    val connectionState: BleConnectionState = BleConnectionState.TurnedOn,
    val devices: List<BleDevice> = emptyList(),
) : ViewState