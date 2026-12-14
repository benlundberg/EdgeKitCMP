package com.app.edgekitcmp.features.showcase.ble.scanning.ui

import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.app.edgekitcmp.ble.api.domain.BleScanRepository
import com.app.edgekitcmp.ble.api.domain.error.BleException
import com.app.edgekitcmp.ble.api.domain.model.BleDevice
import com.app.edgekitcmp.ble.api.domain.model.BleScanSettings
import com.app.edgekitcmp.ble.api.domain.model.BleScanState
import com.app.edgekitcmp.core.permission.PermissionProvider
import com.app.edgekitcmp.core.permission.model.Permission
import com.app.edgekitcmp.core.permission.model.PermissionState
import com.app.edgekitcmp.core.ui.BaseViewModel
import com.app.edgekitcmp.core.ui.component.snackbar.SnackBarType
import com.app.edgekitcmp.core.ui.model.event.BaseEvent
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.features.showcase.ble.scanning.ui.error.ScanningUiExceptionHandler
import com.app.edgekitcmp.features.showcase.ble.scanning.ui.model.ScanningUiEvent
import com.app.edgekitcmp.features.showcase.ble.scanning.ui.model.ScanningUiState
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.collections.copy
import kotlin.coroutines.cancellation.CancellationException
import kotlin.time.Duration.Companion.seconds

class ScanningViewModel(
    private val scanningUiExceptionHandler: ScanningUiExceptionHandler,
    private val permissionProvider: PermissionProvider,
    private val scanRepository: BleScanRepository
) : BaseViewModel<ScanningUiState>(
    initialUiState = ScanningUiState(),
    exceptionHandler = scanningUiExceptionHandler
) {
    private var scanJob: Job? = null

    private val intentEventChannel = Channel<Any>(Channel.BUFFERED)
    val intentEventsFlow = intentEventChannel.receiveAsFlow()

    fun onStartScan() {
        if (scanJob?.isActive == true) return

        launch {
            val permission = permissionProvider.requestPermission(Permission.Bluetooth)

            when (permission) {
                PermissionState.Granted -> startScan()
                PermissionState.Denied -> scanningUiExceptionHandler.handleException(BleException.PermissionDenied())
                    ?.let { event -> sendEvent(event) }

                else -> Unit
            }
        }
    }

    private fun startScan() {
        val isIos = false

        if (!isIos && !permissionProvider.checkAvailability(Permission.Location)) {
            sendEvent(ScanningUiEvent.LocationDisabled)
            return
        }

        val previous = scanJob
        scanJob = viewModelScope.launch {
            previous?.cancelAndJoin()

            beginScan()
            try {
                withTimeoutOrNull(30.seconds) {
                    scanRepository.scan(
                        scanSettings = BleScanSettings(
                            namePatternRegex = ".*AB4.*",
                        )
                    )
                        .collect { scanResult ->
                            when {
                                scanResult.platformSpecificData is BleDevice -> {
                                    val device = scanResult.platformSpecificData as BleDevice
                                    setState {
                                        it.copy(
                                            discoveredDevices = if (it.discoveredDevices.any { d ->
                                                    device.address.equals(
                                                        d.address,
                                                        ignoreCase = true
                                                    )
                                                }) state.discoveredDevices else state.discoveredDevices + device
                                        )
                                    }
                                }

                                else -> scanResult.platformSpecificData?.let { data ->
                                    intentEventChannel.send(data)
                                } ?: Unit
                            }
                        }
                }

                val foundAny = state.discoveredDevices.isNotEmpty()
                if (!foundAny) showNoDeviceFound()
            } catch (e: CancellationException) {
                // Normal stop (user or connect). Must be rethrown so the coroutine actually ends.
                throw e
            } catch (e: Exception) {
                sendEvent(scanningUiExceptionHandler.handleException(e))
            } finally {
                endScan()
            }
        }
    }

    private fun showNoDeviceFound() {
        sendEvent(
            event = BaseEvent.ShowMessage(
                message = UiText.Plain("No device was found"),
                type = SnackBarType.INFO
            )
        )
    }

    fun beginScan() {
        scanRepository.setState(BleScanState.Scanning)

        setState {
            it.copy(
                isScanning = true,
                discoveredDevices = emptyList()
            )
        }
    }

    private fun endScan() {
        scanRepository.setState(BleScanState.Idle)

        setState { state -> state.copy(isScanning = false) }
    }

    fun onStopScan() {
        scanJob?.cancel()
    }
}