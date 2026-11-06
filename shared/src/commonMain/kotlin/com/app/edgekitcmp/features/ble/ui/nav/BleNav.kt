package com.app.edgekitcmp.features.ble.ui.nav

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.app.edgekitcmp.features.ble.ui.BleScreen
import kotlinx.serialization.Serializable

@Serializable
object BleRoute

fun NavGraphBuilder.bleNav(
    navHostController: NavHostController
) {
    composable<BleRoute> {
        BleScreen(
            onBack = { navHostController.popBackStack() }
        )
    }
}