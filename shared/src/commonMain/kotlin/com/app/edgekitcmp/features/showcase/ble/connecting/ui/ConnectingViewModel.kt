package com.app.edgekitcmp.features.showcase.ble.connecting.ui

import androidx.lifecycle.SavedStateHandle
import androidx.navigation.toRoute
import com.app.edgekitcmp.core.ui.BaseViewModel
import com.app.edgekitcmp.features.showcase.ble.connecting.ui.error.ConnectingUiExceptionHandler
import com.app.edgekitcmp.features.showcase.ble.connecting.ui.model.ConnectingUiState
import com.app.edgekitcmp.features.showcase.ble.ui.nav.Connecting

class ConnectingViewModel(
    savedStateHandle: SavedStateHandle,
    connectingUiExceptionHandler: ConnectingUiExceptionHandler
) : BaseViewModel<ConnectingUiState>(
    initialUiState = ConnectingUiState(),
    exceptionHandler = connectingUiExceptionHandler
) {
    private val deviceAddress = savedStateHandle.toRoute<Connecting>().deviceAddress
}