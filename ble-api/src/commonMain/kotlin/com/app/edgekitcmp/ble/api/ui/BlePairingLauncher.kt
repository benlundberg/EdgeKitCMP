package com.app.edgekitcmp.ble.api.ui

import androidx.compose.runtime.Composable
import com.app.edgekitcmp.ble.api.domain.model.BleDevice
import kotlinx.coroutines.flow.Flow

@Composable
expect fun BlePairingLauncher(
    intentsFlow: Flow<Any>,
    onPairedComplete: (String) -> Unit,
    onPairedCanceled: () -> Unit,
)