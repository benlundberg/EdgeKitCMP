package com.app.edgekitcmp.core.ui.nav

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.app.edgekitcmp.features.ble.ui.nav.bleNav
import com.app.edgekitcmp.features.components.ui.nav.componentsNav
import com.app.edgekitcmp.features.ecommerce.favorites.ui.nav.favoritesNav
import com.app.edgekitcmp.features.ecommerce.products.details.ui.nav.productDetailsNav
import com.app.edgekitcmp.features.ecommerce.products.ui.nav.productsNav
import com.app.edgekitcmp.features.home.ui.nav.HomeRoute
import com.app.edgekitcmp.features.home.ui.nav.homeNav
import com.app.edgekitcmp.features.notes.ui.nav.notesNav
import com.app.edgekitcmp.features.settings.ui.nav.settingsNav
import com.app.edgekitcmp.features.snackbar.ui.nav.snackBarNav

@Composable
fun NavigationComponent(
    navHostController: NavHostController,
) {
    NavHost(
        navController = navHostController,
        startDestination = HomeRoute
    ) {
        homeNav(navHostController)
        settingsNav(navHostController)
        snackBarNav(navHostController)
        componentsNav(navHostController)

        // Ble
        bleNav(navHostController)

        // Ecommerce
        productsNav(navHostController)
        productDetailsNav(navHostController)
        favoritesNav(navHostController)

        // Notes
        notesNav(navHostController)
    }
}