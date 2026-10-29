package com.app.edgekitcmp.features.components.ui.nav

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.app.edgekitcmp.features.components.ui.ComponentsScreen
import kotlinx.serialization.Serializable

@Serializable
object ComponentsRoute

fun NavGraphBuilder.componentsNav(navHostController: NavHostController) {
    composable<ComponentsRoute> {
        ComponentsScreen(
            onBack = { navHostController.popBackStack() }
        )
    }
}