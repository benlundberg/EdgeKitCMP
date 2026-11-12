package com.app.edgekitcmp.features.ble.ui

import com.app.edgekitcmp.ble.api.domain.BleConnectionRepository
import com.app.edgekitcmp.ble.api.domain.BleConnectionStateRepository
import com.app.edgekitcmp.ble.api.domain.BleScanRepository
import com.app.edgekitcmp.ble.api.domain.model.BleConnectionState
import com.app.edgekitcmp.ble.api.domain.model.BleDevice
import com.app.edgekitcmp.core.notification.NotificationProvider
import com.app.edgekitcmp.core.notification.model.PushNotificationItem
import com.app.edgekitcmp.core.notification.model.PushNotificationType
import com.app.edgekitcmp.core.permission.PermissionProvider
import com.app.edgekitcmp.core.permission.model.Permission
import com.app.edgekitcmp.core.permission.model.PermissionState
import com.app.edgekitcmp.core.ui.BaseViewModel
import com.app.edgekitcmp.core.ui.component.snackbar.SnackBarType
import com.app.edgekitcmp.core.ui.model.event.BaseEvent
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.features.ble.ui.error.BleUiExceptionHandler
import com.app.edgekitcmp.features.ble.ui.model.BleUiState
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.receiveAsFlow

class BleViewModel(
    private val bleUiExceptionHandler: BleUiExceptionHandler,
    bleConnectionStateRepository: BleConnectionStateRepository,
    private val bleScanRepository: BleScanRepository,
    private val bleConnectionRepository: BleConnectionRepository,
    private val permissionProvider: PermissionProvider,
    private val notificationProvider: NotificationProvider
) : BaseViewModel<BleUiState>(initialUiState = BleUiState(), bleUiExceptionHandler) {

    private var scanJob: Job? = null

    private val intentEventChannel = Channel<Any>(Channel.BUFFERED)
    val intentEventsFlow = intentEventChannel.receiveAsFlow()

    init {
        bleConnectionStateRepository.connectionState.collectToState { connectionState ->
            copy(
                connectionState = connectionState,
                connectedDevice = (connectionState as? BleConnectionState.Connected)?.device
                    ?: state.connectedDevice
            )
        }
    }

    fun onScan() {
        scanJob?.cancel()

        scanJob = launch(
            onError = {
                setState { it.copy(isScanning = false) }
            }
        ) {
            val permissionState = permissionProvider.requestPermission(Permission.Bluetooth)
            if (permissionState != PermissionState.Granted) return@launch

            val notificationPermission = permissionProvider.requestPermission(Permission.Notifications)
            if (notificationPermission == PermissionState.Granted) {
                notificationProvider.send(
                    model = PushNotificationItem(
                        type = PushNotificationType.GENERAL,
                        title = "Scanning...",
                        text = "Searching for BLE device..."
                    )
                )
            }

            setState { it.copy(isScanning = true) }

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
                    when {
                        scanResult.platformSpecificData is BleDevice -> {
                            val device = scanResult.platformSpecificData as BleDevice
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

                        else -> scanResult.platformSpecificData?.let { data ->
                            intentEventChannel.send(data)
                        } ?: Unit
                    }
                }
        }
    }

    fun onStopScan() {
        scanJob?.cancel()
        scanJob = null

        setState { it.copy(isScanning = false) }
    }

    fun onConnect(address: String) {
        setState { it.copy(devices = emptyList()) }
        launch { bleConnectionRepository.connectToDevice(address) }
    }

    fun onDisconnect() {
        launch { bleConnectionRepository.disconnect() }
    }
}