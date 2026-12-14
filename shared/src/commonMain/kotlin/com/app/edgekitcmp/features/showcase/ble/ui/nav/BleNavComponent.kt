package com.app.edgekitcmp.features.showcase.ble.ui.nav

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.app.edgekitcmp.features.showcase.ble.connecting.ui.ConnectingScreen
import com.app.edgekitcmp.features.showcase.ble.ui.BleScreen
import kotlinx.serialization.Serializable

@Serializable
object BleRoute

@Serializable
data class Connecting(val deviceAddress: String)

fun NavGraphBuilder.bleNav(
    navHostController: NavHostController
) {
    composable<BleRoute> {
        BleScreen(
            onBack = { navHostController.popBackStack() },
            onConnecting = { address ->
                navHostController.navigate(Connecting(address))
            },
            onDeviceClicked = { device ->

            }
        )
    }

    composable<Connecting> {
        ConnectingScreen(
            onContinue = { navHostController.navigate(BleRoute) }
        )
    }
}