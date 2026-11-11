package com.app.edgekitcmp.ble.api.data.source

import com.app.edgekitcmp.ble.api.domain.model.BleConnectionState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

internal class BleConnectionStateDataSourceImpl : BleConnectionStateDataSource {

    private val _connectionState: MutableStateFlow<BleConnectionState> = MutableStateFlow(BleConnectionState.Disconnected())

    override val connectionState: StateFlow<BleConnectionState>
        get() = _connectionState.asStateFlow()

    override fun setConnectionState(state: BleConnectionState) {
        _connectionState.value = state
    }
}