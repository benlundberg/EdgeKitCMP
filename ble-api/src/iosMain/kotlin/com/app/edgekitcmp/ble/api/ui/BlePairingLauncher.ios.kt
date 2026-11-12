package com.app.edgekitcmp.ble.api.ui

import androidx.compose.runtime.Composable
import kotlinx.coroutines.flow.Flow

@Composable
actual fun BlePairingLauncher(
    intentsFlow: Flow<Any>,
    onPairedComplete: (String) -> Unit,
    onPairedCanceled: () -> Unit
) {
}