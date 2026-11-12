package com.app.edgekitcmp.ble.api.ui

import android.app.Activity
import android.bluetooth.le.ScanResult
import android.companion.AssociationInfo
import android.companion.CompanionDeviceManager
import android.content.Intent
import android.content.IntentSender
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.flow.Flow

@Composable
actual fun BlePairingLauncher(
    intentsFlow: Flow<Any>,
    onPairedComplete: (String) -> Unit,
    onPairedCanceled: () -> Unit
) {
    val lifeCycleOwner = LocalLifecycleOwner.current

    val resultLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartIntentSenderForResult(),
        onResult = { result ->
            when (result.resultCode) {
                Activity.RESULT_OK -> {
                    extractDeviceAddress(result.data)?.let { address ->
                        onPairedComplete(address)
                    } ?: onPairedCanceled()
                }
                else -> onPairedCanceled()
            }
        }
    )

    LaunchedEffect(lifeCycleOwner) {
        lifeCycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            intentsFlow.collect { intent ->
                (intent as? IntentSender)?.let { sender ->
                    resultLauncher.launch(IntentSenderRequest.Builder(intentSender = sender).build())
                }
            }
        }
    }
}

/**
 * Extracts the MAC address from the pairing result intent.
 * Handles API level differences for CompanionDeviceManager extras.
 */
private fun extractDeviceAddress(data: Intent?): String? {
    if (data == null) return null

    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        // Try the modern AssociationInfo extra first
        val associationInfo = data.getParcelableExtra(
            CompanionDeviceManager.EXTRA_ASSOCIATION,
            AssociationInfo::class.java
        )

        // Fallback to the device extra (which might contain ScanResult, BluetoothDevice, etc.)
        @Suppress("DEPRECATION")
        val scanResult = data.getParcelableExtra(
            CompanionDeviceManager.EXTRA_DEVICE,
            ScanResult::class.java
        )

        scanResult?.device?.address ?: associationInfo?.deviceMacAddress?.toString()?.uppercase()
    } else {
        @Suppress("DEPRECATION")
        val scanResult = data.getParcelableExtra<ScanResult>(CompanionDeviceManager.EXTRA_DEVICE)
        scanResult?.device?.address
    }
}