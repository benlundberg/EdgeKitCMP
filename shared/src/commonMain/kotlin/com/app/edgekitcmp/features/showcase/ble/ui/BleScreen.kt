package com.app.edgekitcmp.features.showcase.ble.ui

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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.regular.Bluetooth
import com.adamglin.phosphoricons.regular.BluetoothConnected
import com.adamglin.phosphoricons.regular.BluetoothSlash
import com.adamglin.phosphoricons.regular.BluetoothX
import com.app.edgekitcmp.ble.api.domain.model.BleDevice
import com.app.edgekitcmp.core.ui.component.button.CustomButton
import com.app.edgekitcmp.core.ui.component.scaffold.CustomScaffold
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme
import com.app.edgekitcmp.core.ui.theme.bold
import com.app.edgekitcmp.features.showcase.ble.scanning.ui.ScanningModalScreen
import com.app.edgekitcmp.features.showcase.ble.ui.model.BleUiEvent
import com.app.edgekitcmp.features.showcase.ble.ui.model.BleUiState
import com.app.edgekitcmp.resources.Res
import com.app.edgekitcmp.resources.active_device_title
import com.app.edgekitcmp.resources.bluetooth_off_body
import com.app.edgekitcmp.resources.bluetooth_off_title
import com.app.edgekitcmp.resources.devices_title
import com.app.edgekitcmp.resources.empty_devices_list
import com.app.edgekitcmp.resources.gen_bluetooth
import com.app.edgekitcmp.resources.scan_btn
import com.app.edgekitcmp.resources.turn_on_bluetooth_btn
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun BleScreen(
    viewModel: BleViewModel = koinViewModel(),
    onBack: () -> Unit,
    onConnecting: (String) -> Unit,
    onDeviceClicked: (BleDevice) -> Unit
) {
    val state by viewModel.stateFlow.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadDevices()
    }

    var isScanningVisible by remember { mutableStateOf(false) }

    CustomScaffold(
        title = stringResource(Res.string.gen_bluetooth),
        onBack = onBack,
        snackbarEventFlow = viewModel.eventsFlow,
        onEvent = { event ->
            if (event is BleUiEvent.OnConnecting) onConnecting(event.address)
        }
    ) {
        if (state.isBleDisabled) BleDisabledContent(viewModel::onTurnOnBluetooth)
        else {
            BleContent(
                state = state,
                onScan = { isScanningVisible = true },
                onDeviceClicked = onDeviceClicked
            )
        }
    }

    if (isScanningVisible) {
        ScanningModalScreen(
            onConnect = viewModel::onConnect,
            onDismiss = {
                isScanningVisible = false
            },
            onEvent = {
                viewModel.onEvent(it)
            }
        )
    }
}

@Composable
private fun BleDisabledContent(
    onTurnOnBluetooth: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(AppTheme.spacings.defaultPagePadding),
        contentAlignment = Alignment.Center
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.l)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
            ) {
                Icon(
                    imageVector = RegularGroup.BluetoothSlash,
                    modifier = Modifier.size(48.dp).align(Alignment.CenterHorizontally),
                    contentDescription = null
                )
                Text(
                    text = stringResource(Res.string.bluetooth_off_title).uppercase(),
                    style = MaterialTheme.typography.titleMedium.bold,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = stringResource(Res.string.bluetooth_off_body),
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }
            CustomButton(
                label = stringResource(Res.string.turn_on_bluetooth_btn),
                onClick = onTurnOnBluetooth,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun BleContent(
    state: BleUiState,
    onScan: () -> Unit,
    onDeviceClicked: (BleDevice) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(AppTheme.spacings.defaultPagePadding)
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .weight(1f)
        ) {
            state.activeDevice?.let { device ->
                Text(
                    text = stringResource(Res.string.active_device_title).uppercase(),
                    style = MaterialTheme.typography.titleMedium.bold
                )
                Spacer(modifier = Modifier.height(AppTheme.spacings.s))
                BleDeviceContent(device, onClick = onDeviceClicked)
                Spacer(modifier = Modifier.height(AppTheme.spacings.l))
            }

            Text(
                text = stringResource(Res.string.devices_title).uppercase(),
                style = MaterialTheme.typography.titleMedium.bold
            )
            Spacer(modifier = Modifier.height(AppTheme.spacings.s))
            if (state.devices.isNotEmpty()) {
                state.devices.forEach { device ->
                    BleDeviceContent(device, onClick = onDeviceClicked)
                    Spacer(modifier = Modifier.height(AppTheme.spacings.xs))
                }
            } else {
                Text(
                    text = stringResource(Res.string.empty_devices_list),
                    style = MaterialTheme.typography.titleSmall
                )
            }
        }

        CustomButton(
            label = stringResource(Res.string.scan_btn),
            onClick = onScan,
            leadingIcon = {
                Icon(imageVector = RegularGroup.Bluetooth, contentDescription = null)
            },
            enabled = state.activeDevice == null,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun BleDeviceContent(
    device: BleDevice,
    onClick: (BleDevice) -> Unit
) {
    val containerColor =
        if (device.isConnected) AppTheme.color.primary else MaterialTheme.colorScheme.surfaceContainer
    val contentColor =
        if (device.isConnected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface

    Row(
        modifier = Modifier
            .clickable { onClick(device) }
            .background(containerColor)
            .fillMaxWidth()
            .padding(AppTheme.spacings.m),
        horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.s)
    ) {
        Icon(
            imageVector = if (device.isConnected) RegularGroup.BluetoothConnected else RegularGroup.BluetoothX,
            contentDescription = null,
            tint = contentColor
        )
        Text(
            text = device.name ?: "Unknown",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.align(Alignment.CenterVertically),
            color = contentColor
        )
    }
}

@Composable
private fun BleContentPreview(
    devices: List<BleDevice> = emptyList(),
    device: BleDevice? = null
) {
    BleContent(
        state = BleUiState(
            activeDevice = device,
            devices = devices,
        ),
        onScan = {},
        onDeviceClicked = {}
    )
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    BasePreview {
        BleContentPreview(
            device = BleDevice(
                address = "AA:BB:CC:00:00:01",
                name = "Demo device A",
                isConnected = true
            ),
            devices = listOf(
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
@Preview(showBackground = true)
private fun EmptyLightPreview() {
    BasePreview {
        BleContentPreview()
    }
}


@Composable
@Preview(showBackground = true)
private fun TurnOnBleLightPreview() {
    BasePreview {
        BleDisabledContent { }
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    BasePreview(darkTheme = true) {
        BleContentPreview(
            device = BleDevice(
                address = "AA:BB:CC:00:00:01",
                name = "Demo device A",
                isConnected = true
            ),
            devices = listOf(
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
@Preview(showBackground = true)
private fun EmptyDarkPreview() {
    BasePreview(darkTheme = true) {
        BleContentPreview()
    }
}

@Composable
@Preview(showBackground = true)
private fun TurnOnBleDarkPreview() {
    BasePreview(darkTheme = true) {
        BleDisabledContent { }
    }
}