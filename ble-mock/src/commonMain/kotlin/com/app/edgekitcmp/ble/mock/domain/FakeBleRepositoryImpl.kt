package com.app.edgekitcmp.ble.mock.domain

import com.app.edgekitcmp.ble.api.data.source.BleConnectionStateDataSource
import com.app.edgekitcmp.ble.api.domain.BleCommandRepository
import com.app.edgekitcmp.ble.api.domain.BleConnectionRepository
import com.app.edgekitcmp.ble.api.domain.BleConnectionStateRepository
import com.app.edgekitcmp.ble.api.domain.BleScanRepository
import com.app.edgekitcmp.ble.api.domain.model.BleCommand
import com.app.edgekitcmp.ble.api.domain.model.BleConnectionState
import com.app.edgekitcmp.ble.api.domain.model.BleDevice
import com.app.edgekitcmp.ble.api.domain.model.BleScanResult
import com.app.edgekitcmp.ble.api.domain.model.BleScanSettings
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlin.time.Duration.Companion.milliseconds

internal class FakeBleRepositoryImpl(
    private val bleConnectionStateDataSource: BleConnectionStateDataSource
) : BleConnectionRepository, BleCommandRepository, BleScanRepository, BleConnectionStateRepository {

    private val fakeDevices =
        listOf("AA:BB:CC:00:00:01" to "Demo device A", "AA:BB:CC:00:00:02" to "Demo device B")

    override val currentMtuSize: StateFlow<Int>
        get() = MutableStateFlow(23)

    override fun connectToDevice(address: String) {
        bleConnectionStateDataSource.setConnectionState(
            state = BleConnectionState.Connected(
                device = BleDevice(
                    address = address,
                    name = fakeDevices.find { it.first == address }?.second
                )
            )
        )
    }

    override suspend fun disconnect() {
        bleConnectionStateDataSource.setConnectionState(state = BleConnectionState.Disconnected)
    }

    @Suppress("UNCHECKED_CAST")
    override suspend fun <T> sendCommand(command: BleCommand<T>): T = when (command) {
        is BleCommand.Read -> byteArrayOf(0x01, 0x02) as T
        else -> Unit as T
    }

    override fun scan(scanSettings: BleScanSettings): Flow<BleScanResult> {
        return flow {
            fakeDevices
                .forEach { (address, name) ->
                    delay(500.milliseconds)
                    emit(
                        BleScanResult(
                            platformSpecificData = BleDevice(
                                address = address,
                                name = name
                            )
                        )
                    )
                }
        }
    }

    override val connectionState: StateFlow<BleConnectionState>
        get() = bleConnectionStateDataSource.connectionState
}