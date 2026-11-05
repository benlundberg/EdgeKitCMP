package com.app.edgekitcmp.features.ecommerce.favorites.ui.nav

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.app.edgekitcmp.features.ecommerce.favorites.ui.FavoritesScreen
import com.app.edgekitcmp.features.ecommerce.products.details.ui.nav.ProductDetailsRoute
import kotlinx.serialization.Serializable

@Serializable
object FavoritesRoute

fun NavGraphBuilder.favoritesNav(
    navHostController: NavHostController
) {
    composable<FavoritesRoute> {
        FavoritesScreen(
            onBack = { navHostController.popBackStack() },
            onProductClick = { id -> navHostController.navigate(ProductDetailsRoute(id)) }
        )
    }
}