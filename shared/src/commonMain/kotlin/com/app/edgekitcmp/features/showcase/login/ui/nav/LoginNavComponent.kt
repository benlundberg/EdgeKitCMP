package com.app.edgekitcmp.features.showcase.login.ui.nav

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.app.edgekitcmp.features.showcase.login.ui.LoginScreen
import kotlinx.serialization.Serializable

@Serializable
object LoginRoute

fun NavGraphBuilder.loginNav(navHostController: NavHostController) {
    this.composable<LoginRoute> {
        LoginScreen(
            onBack = {
                navHostController.navigateUp()
            }
        )
    }
}