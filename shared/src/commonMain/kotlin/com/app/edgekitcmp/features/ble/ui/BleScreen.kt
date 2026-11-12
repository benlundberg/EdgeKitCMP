package com.app.edgekitcmp.features.ble.ui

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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.regular.Bluetooth
import com.adamglin.phosphoricons.regular.Funnel
import com.app.edgekitcmp.ble.api.domain.model.BleConnectionState
import com.app.edgekitcmp.ble.api.domain.model.BleDevice
import com.app.edgekitcmp.ble.api.ui.BlePairingLauncher
import com.app.edgekitcmp.core.ui.component.button.ButtonStyle
import com.app.edgekitcmp.core.ui.component.button.CustomButton
import com.app.edgekitcmp.core.ui.component.scaffold.CustomScaffold
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme
import com.app.edgekitcmp.features.ble.ui.model.BleUiState
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun BleScreen(
    viewModel: BleViewModel = koinViewModel(),
    onBack: () -> Unit
) {
    val state by viewModel.stateFlow.collectAsState()

    CustomScaffold(
        title = "Bluetooth",
        onBack = onBack,
        snackbarEventFlow = viewModel.eventsFlow
    ) {
        BleContent(
            state = state,
            onScan = viewModel::onScan,
            onConnect = viewModel::onConnect,
            onDisconnect = viewModel::onDisconnect,
            onCancelScan = viewModel::onStopScan
        )
    }

    BlePairingLauncher(
        intentsFlow = viewModel.intentEventsFlow,
        onPairedComplete = viewModel::onConnect,
        onPairedCanceled = viewModel::onStopScan
    )
}

@Composable
private fun BleContent(
    state: BleUiState,
    onScan: () -> Unit,
    onConnect: (String) -> Unit,
    onDisconnect: () -> Unit,
    onCancelScan: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(AppTheme.spacings.defaultPagePadding),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        Column(modifier = Modifier.weight(1f)) {

            if (state.isScanning) {
                PulsatingBleSearchIcon(Modifier.weight(.5f))
            }

            if (state.devices.isNotEmpty()) {
                Column(
                    modifier = Modifier
                        .verticalScroll(rememberScrollState())
                        .weight(.5f),
                    verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.sm)
                ) {
                    state.devices.forEach { device ->
                        Row(
                            modifier = Modifier
                                .clickable {
                                    onConnect(device.address)
                                }
                                .background(MaterialTheme.colorScheme.surfaceContainer)
                                .fillMaxWidth()
                                .padding(AppTheme.spacings.m),
                            horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.s)
                        ) {
                            Icon(
                                imageVector = RegularGroup.Bluetooth,
                                contentDescription = null
                            )
                            Text(
                                text = device.name ?: "Unknown",
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.align(Alignment.CenterVertically)
                            )
                        }
                    }
                }
            }

            when (state.connectionState) {
                is BleConnectionState.Connected -> {
                    state.connectedDevice?.let { device ->
                        BleDeviceItem(
                            device,
                            isConnected = true,
                            onClick = onDisconnect
                        )
                    }
                }

                BleConnectionState.Connecting -> {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Text(
                            text = "Connecting...",
                            style = MaterialTheme.typography.bodyLarge,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(AppTheme.spacings.l))
                        CircularProgressIndicator(
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )
                        Spacer(modifier = Modifier.height(AppTheme.spacings.l))
                        CustomButton(
                            label = "Cancel",
                            onClick = {

                            },
                            modifier = Modifier.fillMaxWidth(),
                            buttonStyle = ButtonStyle.Text
                        )
                    }
                }

                is BleConnectionState.Disconnected -> {
                    state.connectedDevice?.let { device ->
                        BleDeviceItem(
                            device,
                            isConnected = false,
                            onClick = {
                                onConnect(device.address)
                            }
                        )
                    }
                }

                is BleConnectionState.LostConnection -> {
                    // TODO: Show Lost Connection UI
                }

                BleConnectionState.TurnedOff -> {
                    // TODO: Show BLE turned off UI
                }

                BleConnectionState.TurnedOn -> Unit
            }
        }

        when {
            state.isScanning -> {
                CustomButton(
                    label = "Cancel scan",
                    onClick = onCancelScan,
                    buttonStyle = ButtonStyle.Text,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            state.connectionState !is BleConnectionState.Connecting &&
                    state.connectionState !is BleConnectionState.TurnedOff &&
                    state.connectionState !is BleConnectionState.LostConnection -> {
                CustomButton(
                    label = "Scan filter",
                    onClick = {

                    },
                    leadingIcon = {
                        Icon(
                            imageVector = RegularGroup.Funnel,
                            contentDescription = null
                        )
                    },
                    buttonStyle = ButtonStyle.Secondary,
                    enabled = !state.isScanning && (state.connectionState !is BleConnectionState.Connected),
                    modifier = Modifier.fillMaxWidth()
                )

                CustomButton(
                    label = "Scan",
                    onClick = onScan,
                    leadingIcon = {
                        Icon(imageVector = RegularGroup.Bluetooth, contentDescription = null)
                    },
                    enabled = !state.isScanning && (state.connectionState !is BleConnectionState.Connected),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun BleDeviceItem(bleDevice: BleDevice, isConnected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(AppTheme.spacings.m),
        horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.s),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(24.dp).background(
                if (isConnected) AppTheme.color.green else AppTheme.color.red,
                CircleShape)
        )

        Text(
            text = bleDevice.name ?: bleDevice.address,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier
                .weight(1f)
                .align(Alignment.CenterVertically)
        )

        CustomButton(
            label = if (isConnected) "Disconnect" else "Connect",
            onClick = onClick,
            buttonStyle = ButtonStyle.Text
        )
    }
}

@Composable
private fun PulsatingBleSearchIcon(modifier: Modifier) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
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
    }
}

@Composable
private fun BleContentPreview(
    isScanning: Boolean = false,
    devices: List<BleDevice> = emptyList(),
    device: BleDevice? = null,
    connectionState: BleConnectionState = BleConnectionState.Disconnected()
) {
    BleContent(
        state = BleUiState(
            isScanning = isScanning,
            connectedDevice = device,
            devices = devices,
            connectionState = connectionState
        ),
        onScan = {},
        onConnect = {},
        onDisconnect = {},
        onCancelScan = {}
    )
}

@Composable
@Preview(showBackground = true)
private fun ScanningPreview() {
    BasePreview {
        BleContentPreview(
            isScanning = true,
            devices = listOf(
                BleDevice(
                    address = "AA:BB:CC:00:00:01",
                    name = "Demo device A"
                ),
                BleDevice(
                    address = "AA:BB:CC:00:00:01",
                    name = "Demo device B"
                )
            )
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    BasePreview {
        BleContentPreview(
            isScanning = false,
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    BasePreview(darkTheme = true) {
        BleContentPreview(
            device = BleDevice(
                address = "AA:BB:CC:00:00:01",
                name = "Demo device A"
            ),
            connectionState = BleConnectionState.Connecting
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun ConnectedPreview() {
    BasePreview(darkTheme = true) {
        BleContentPreview(
            device = BleDevice(
                address = "AA:BB:CC:00:00:01",
                name = "Demo device A"
            ),
            connectionState = BleConnectionState.Connected(
                BleDevice(
                    address = "AA:BB:CC:00:00:01",
                    name = "Demo device A"
                )
            )
        )
    }
}