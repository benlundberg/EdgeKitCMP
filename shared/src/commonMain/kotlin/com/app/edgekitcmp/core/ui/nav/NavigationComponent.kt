package com.app.edgekitcmp.core.ui.nav

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.app.edgekitcmp.features.showcase.ui.nav.ShowcaseRoute
import com.app.edgekitcmp.features.showcase.ui.nav.showcaseNav

@Composable
fun NavigationComponent(
    navHostController: NavHostController,
) {
    NavHost(
        navController = navHostController,
        startDestination = ShowcaseRoute
    ) {
        // Showcase
        showcaseNav(navHostController)
    }
}