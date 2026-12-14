package com.app.edgekitcmp.features.showcase.signup.ui.nav

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.app.edgekitcmp.features.showcase.signup.ui.SignUpScreen
import kotlinx.serialization.Serializable

@Serializable
object SignUpRoute

fun NavGraphBuilder.signUpNav(navHostController: NavHostController) {
    this.composable<SignUpRoute> {
        SignUpScreen(
            onBack = { navHostController.navigateUp() },
        )
    }
}
