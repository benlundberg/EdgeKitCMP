package com.app.edgekitcmp.features.showcase.ble.ui

import androidx.lifecycle.viewModelScope
import com.app.edgekitcmp.ble.api.domain.BleConnectionStateRepository
import com.app.edgekitcmp.ble.api.domain.BleDeviceRepository
import com.app.edgekitcmp.ble.api.domain.error.BleException
import com.app.edgekitcmp.ble.api.domain.model.BleConnectionState
import com.app.edgekitcmp.core.permission.PermissionProvider
import com.app.edgekitcmp.core.permission.model.Permission
import com.app.edgekitcmp.core.permission.model.PermissionState
import com.app.edgekitcmp.core.ui.BaseViewModel
import com.app.edgekitcmp.core.ui.model.event.OneTimeEvent
import com.app.edgekitcmp.features.showcase.ble.ui.error.BleUiExceptionHandler
import com.app.edgekitcmp.features.showcase.ble.ui.model.BleUiEvent
import com.app.edgekitcmp.features.showcase.ble.ui.model.BleUiState
import io.ktor.utils.io.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

class BleViewModel(
    private val bleUiExceptionHandler: BleUiExceptionHandler,
    private val bleConnectionStateRepository: BleConnectionStateRepository,
    private val permissionProvider: PermissionProvider,
    private val bleDeviceRepository: BleDeviceRepository
) : BaseViewModel<BleUiState>(
    initialUiState = BleUiState(isLoading = true),
    exceptionHandler = bleUiExceptionHandler
) {
    private var loadJob: Job? = null

    init { observeConnectionState() }

    private fun observeConnectionState() {
        bleConnectionStateRepository.connectionState.onEach { connectionState ->

            setState { it.copy(isBleDisabled = connectionState is BleConnectionState.TurnedOff) }

            when (connectionState) {
                is BleConnectionState.Disconnected,
                is BleConnectionState.LostConnection,
                is BleConnectionState.Bonded,
                is BleConnectionState.Bonding -> Unit

                is BleConnectionState.Connected -> {
                    if (state.activeDevice == null) loadDevices()
                }

                is BleConnectionState.Connecting -> {
                    sendEvent(BleUiEvent.OnConnecting(connectionState.address))
                }

                BleConnectionState.TurnedOff,
                BleConnectionState.TurnedOn -> {
                    loadDevices()
                }
            }

        }.launchIn(viewModelScope)
    }

    fun loadDevices() {
        loadJob?.cancel()
        loadJob = viewModelScope.launch {
            try {
                val permission = permissionProvider.requestPermission(Permission.Bluetooth)
                if (permission != PermissionState.Granted) return@launch

                val devices = bleDeviceRepository.getDeviceList()

                setState {
                    it.copy(
                        activeDevice = devices.firstOrNull { device -> device.isConnected },
                        devices = devices.filter { device -> !device.isConnected }
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                if (e is BleException.PermissionDenied) {
                    permissionProvider.requestPermission(Permission.Bluetooth)
                }

                bleUiExceptionHandler.handleException(e)?.let { sendEvent(it) }
            } finally {
                setState { state -> state.copy(isLoading = false) }
            }
        }
    }

    fun onTurnOnBluetooth() {
        permissionProvider.openSettings(Permission.Bluetooth)
    }

    fun onEvent(event: OneTimeEvent) {
        sendEvent(event)
    }

    fun onConnect(address: String) {
        launch(
            onError = {
                // Set disconnection on state
            }
        ) {
            // DO connect to device
        }
    }
}