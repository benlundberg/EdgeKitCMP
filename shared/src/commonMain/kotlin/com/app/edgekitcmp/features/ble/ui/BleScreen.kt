package com.app.edgekitcmp.features.ble.ui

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.regular.Bluetooth
import com.app.edgekitcmp.ble.api.domain.model.BleConnectionState
import com.app.edgekitcmp.ble.api.domain.model.BleDevice
import com.app.edgekitcmp.core.ui.component.button.ButtonStyle
import com.app.edgekitcmp.core.ui.component.button.CustomButton
import com.app.edgekitcmp.core.ui.component.loading.CustomLoading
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
            onDisconnect = viewModel::onDisconnect
        )
    }
}

@Composable
private fun BleContent(
    state: BleUiState,
    onScan: () -> Unit,
    onConnect: (String) -> Unit,
    onDisconnect: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(AppTheme.spacings.defaultPagePadding)
    ) {
        Column(
            modifier = Modifier.weight(1f)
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
                Spacer(modifier = Modifier.height(2.dp))
            }

            if (state.isScanning) {
                CustomLoading()
            } else {
                state.connectedDevice?.let { device ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.sm)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .background(
                                    color = when (state.connectionState) {
                                        is BleConnectionState.Connected -> AppTheme.color.green
                                        is BleConnectionState.LostConnection,
                                        BleConnectionState.Connecting -> AppTheme.color.orange

                                        is BleConnectionState.Disconnected -> AppTheme.color.red
                                        BleConnectionState.TurnedOff -> AppTheme.color.gray500
                                        BleConnectionState.TurnedOn -> AppTheme.color.gray100
                                    },
                                    shape = CircleShape
                                )
                                .align(Alignment.CenterVertically)
                        )


                        Text(
                            text = device.name ?: "Unknown",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.align(Alignment.CenterVertically)
                        )
                        Spacer(modifier = Modifier.weight(1f))
                        CustomButton(
                            label = "Disconnect",
                            onClick = onDisconnect,
                            buttonStyle = ButtonStyle.Text
                        )
                    }
                }
            }
        }

        CustomButton(
            label = "Scan",
            onClick = onScan,
            enabled = !state.isScanning && (state.connectionState !is BleConnectionState.Connected),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun BleContentPreview(
    isScanning: Boolean = false,
    devices: List<BleDevice> = emptyList(),
    device: BleDevice? = null
) {
    BleContent(
        state = BleUiState(
            isScanning = isScanning,
            connectedDevice = device,
            devices = devices,
            connectionState = device?.let { BleConnectionState.Connected(it) }
                ?: BleConnectionState.TurnedOn
        ),
        onScan = {},
        onConnect = {},
        onDisconnect = {}
    )
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    BasePreview {
        BleContentPreview(
            isScanning = true,
            devices = listOf(
                BleDevice(
                    address = "AA:BB:CC:00:00:01",
                    name = "Demo device A"
                ),
                BleDevice(
                    address = "AA:BB:CC:00:00:02",
                    name = "Demo device B"
                )
            )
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
            )
        )
    }
}