package com.app.edgekitcmp.features.showcase.ble.scanning.ui

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.regular.Bluetooth
import com.adamglin.phosphoricons.regular.BluetoothConnected
import com.adamglin.phosphoricons.regular.BluetoothX
import com.app.edgekitcmp.ble.api.domain.model.BleDevice
import com.app.edgekitcmp.core.ui.component.button.ButtonStyle
import com.app.edgekitcmp.core.ui.component.button.CustomButton
import com.app.edgekitcmp.core.ui.model.event.OneTimeEvent
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme
import com.app.edgekitcmp.core.ui.theme.bold
import com.app.edgekitcmp.resources.Res
import com.app.edgekitcmp.resources.gen_cancel
import com.app.edgekitcmp.resources.gen_connect
import com.app.edgekitcmp.resources.scan_in_progress
import com.app.edgekitcmp.resources.tap_to_connect
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScanningModalScreen(
    viewModel: ScanningViewModel = koinViewModel(),
    onConnect: (String) -> Unit,
    onDismiss: () -> Unit,
    onEvent: (OneTimeEvent) -> Unit
) {
    val state by viewModel.stateFlow.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.onStartScan()

        viewModel.eventsFlow.collect { event ->
            onDismiss()
            onEvent(event)
        }
    }

    val sheetState = rememberBottomSheetState(
        initialValue = SheetValue.Hidden,
        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded)
    )

    ModalBottomSheet(
        onDismissRequest = {
            viewModel.onStopScan()
            onDismiss()
        },
        sheetState = sheetState,
        modifier = Modifier.fillMaxHeight(),
        dragHandle = null
    ) {
        ScanningContent(
            onDismiss = {
                viewModel.onStopScan()
                onDismiss()
            },
            isScanning = state.isScanning,
            discoveredDevices = state.discoveredDevices,
            onConnect = { address ->
                viewModel.onStopScan()
                onConnect(address)
                onDismiss()
            },
        )
    }
}

@Composable
private fun ScanningContent(
    onDismiss: () -> Unit,
    isScanning: Boolean,
    discoveredDevices: List<BleDevice>,
    onConnect: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(AppTheme.spacings.defaultPagePadding)
    ) {
        if (isScanning && discoveredDevices.isEmpty()) {
            PulsatingBleSearchIcon()
            Spacer(modifier = Modifier.height(AppTheme.spacings.m))
            Text(
                text = stringResource(Res.string.scan_in_progress),
                style = MaterialTheme.typography.titleMedium.bold,
                modifier = Modifier.align(Alignment.CenterHorizontally),
            )
        } else {
            BluetoothScanIcon()
            Spacer(modifier = Modifier.height(AppTheme.spacings.m))
            Text(
                text = stringResource(Res.string.tap_to_connect),
                style = MaterialTheme.typography.titleMedium.bold,
                modifier = Modifier.align(Alignment.CenterHorizontally),
            )
        }

        Spacer(modifier = Modifier.height(AppTheme.spacings.l))

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.xs)
        ) {
            discoveredDevices.forEach { device ->
                Row(
                    modifier = Modifier
                        .clickable { onConnect(device.address) }
                        .background(MaterialTheme.colorScheme.surfaceContainer)
                        .fillMaxWidth()
                        .padding(AppTheme.spacings.m),
                    horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.s)
                ) {
                    Icon(
                        imageVector = if (device.isConnected) RegularGroup.BluetoothConnected else RegularGroup.BluetoothX,
                        contentDescription = null,
                    )
                    Text(
                        text = device.name ?: "Unknown",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier
                            .weight(1f)
                            .align(Alignment.CenterVertically),
                    )
                    Text(
                        text = stringResource(Res.string.gen_connect).uppercase(),
                        style = MaterialTheme.typography.bodyLarge.bold,
                        modifier = Modifier.align(Alignment.CenterVertically),
                        color = AppTheme.color.primary
                    )
                }
            }
        }

        CustomButton(
            label = stringResource(Res.string.gen_cancel),
            onClick = onDismiss,
            modifier = Modifier.fillMaxWidth(),
            buttonStyle = ButtonStyle.Text
        )
    }
}

@Composable
private fun PulsatingBleSearchIcon() {
    Box(contentAlignment = Alignment.Center) {
        Column(
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.l)
        ) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                // 1. Create the infinite transition
                val infiniteTransition = rememberInfiniteTransition(label = "PulseTransition")

                // 2. Animate the scale and alpha of the pulse ring
                val scale by infiniteTransition.animateFloat(
                    initialValue = 1f,
                    targetValue = 2.5f,
                    animationSpec = infiniteRepeatable(
                        animation = tween(1200, easing = FastOutSlowInEasing),
                        repeatMode = RepeatMode.Restart
                    ),
                    label = "PulseScale"
                )

                val alpha by infiniteTransition.animateFloat(
                    initialValue = 0.5f,
                    targetValue = 0f,
                    animationSpec = infiniteRepeatable(
                        animation = tween(1200, easing = FastOutSlowInEasing),
                        repeatMode = RepeatMode.Restart
                    ),
                    label = "PulseAlpha"
                )

                // The Pulse Ring (Animated)
                Surface(
                    modifier = Modifier
                        .size(120.dp)
                        .graphicsLayer {
                            scaleX = scale
                            scaleY = scale
                            this.alpha = alpha
                        },
                    shape = CircleShape,
                    color = AppTheme.color.primary
                ) { }

                BluetoothScanIcon()
            }
        }
    }
}

@Composable
private fun BluetoothScanIcon() {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier
                .size(120.dp),
            shape = CircleShape,
            color = AppTheme.color.primary,
        ) {
            Icon(
                imageVector = RegularGroup.Bluetooth,
                modifier = Modifier.padding(AppTheme.spacings.l),
                tint = AppTheme.color.white,
                contentDescription = null
            )
        }
    }
}

@Composable
@Preview
private fun LightPreview() {
    BasePreview {
        ScanningContent(
            onDismiss = {},
            isScanning = false,
            onConnect = {},
            discoveredDevices = listOf(
                BleDevice(
                    address = "AA:BB:CC:00:00:01",
                    name = "Demo device B"
                ),
                BleDevice(
                    address = "AA:BB:CC:00:00:01",
                    name = "Demo device C"
                )
            )
        )
    }
}

@Composable
@Preview
private fun DarkPreview() {
    BasePreview(darkTheme = true) {
        ScanningContent(
            onDismiss = {},
            isScanning = true,
            onConnect = {},
            discoveredDevices = emptyList()
        )
    }
}