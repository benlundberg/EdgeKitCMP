package com.app.edgekitcmp.ble.api.data.source

import com.app.edgekitcmp.ble.api.domain.model.BleScanState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class BleScanStateDataSourceImpl : BleScanStateDataSource {

    private val _scanState: MutableStateFlow<BleScanState> = MutableStateFlow(BleScanState.Idle)

    override val scanState: StateFlow<BleScanState>
        get() = _scanState.asStateFlow()

    override fun setScanState(state: BleScanState) {
        _scanState.value = state
    }
}