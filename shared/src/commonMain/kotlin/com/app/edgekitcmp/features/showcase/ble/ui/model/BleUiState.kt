package com.app.edgekitcmp.features.showcase.ble.ui.model

import com.app.edgekitcmp.ble.api.domain.model.BleDevice
import com.app.edgekitcmp.core.ui.model.ViewState

data class BleUiState(
    val isLoading: Boolean = false,
    val activeDevice: BleDevice? = null,
    val devices: List<BleDevice> = emptyList(),
    val isBleDisabled: Boolean = false
) : ViewState