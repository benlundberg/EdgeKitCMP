package com.app.edgekitcmp.features.ble.ui

import com.app.edgekitcmp.ble.api.domain.BleConnectionRepository
import com.app.edgekitcmp.ble.api.domain.BleConnectionStateRepository
import com.app.edgekitcmp.ble.api.domain.BleScanRepository
import com.app.edgekitcmp.ble.api.domain.model.BleConnectionState
import com.app.edgekitcmp.ble.api.domain.model.BleDevice
import com.app.edgekitcmp.core.ui.BaseViewModel
import com.app.edgekitcmp.core.ui.component.snackbar.SnackBarType
import com.app.edgekitcmp.core.ui.model.event.BaseEvent
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.features.ble.ui.error.BleUiExceptionHandler
import com.app.edgekitcmp.features.ble.ui.model.BleUiState
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onCompletion

class BleViewModel(
    private val bleUiExceptionHandler: BleUiExceptionHandler,
    bleConnectionStateRepository: BleConnectionStateRepository,
    private val bleScanRepository: BleScanRepository,
    private val bleConnectionRepository: BleConnectionRepository
) : BaseViewModel<BleUiState>(initialUiState = BleUiState(), bleUiExceptionHandler) {

    private var scanJob: Job? = null

    init {
        bleConnectionStateRepository.connectionState.collectToState { connectionState ->
            copy(
                connectionState = connectionState,
                connectedDevice = (connectionState as? BleConnectionState.Connected)?.device ?: state.connectedDevice
            )
        }
    }

    fun onScan() {
        scanJob?.cancel()

        setState { it.copy(isScanning = true) }

        scanJob = launch(
            onError = {
                setState { it.copy(isScanning = false) }
            }
        ) {
            bleScanRepository.scan()
                .catch { e ->
                    bleUiExceptionHandler.handleException(e)
                    sendEvent(
                        event = BaseEvent.ShowMessage(
                            message = UiText.Plain("No device was found"),
                            type = SnackBarType.INFO
                        )
                    )
                }.onCompletion {
                    setState { state ->
                        state.copy(
                            isScanning = false,
                        )
                    }
                }.collect { scanResult ->
                    (scanResult.platformSpecificData as? BleDevice)?.let { device ->
                        setState { state ->
                            state.copy(
                                devices = if (state.devices.any {
                                        it.address.equals(
                                            device.address,
                                            ignoreCase = true
                                        )
                                    }) state.devices else state.devices + device
                            )
                        }
                    }
                }
        }
    }

    fun onConnect(address: String) {
        setState { it.copy(devices = emptyList()) }
        launch { bleConnectionRepository.connectToDevice(address) }
    }

    fun onDisconnect() {
        launch { bleConnectionRepository.disconnect() }
    }
}