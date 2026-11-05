package com.app.edgekitcmp.features.ecommerce.products.ui.nav

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.app.edgekitcmp.features.ecommerce.favorites.ui.nav.FavoritesRoute
import com.app.edgekitcmp.features.ecommerce.products.details.ui.nav.ProductDetailsRoute
import com.app.edgekitcmp.features.ecommerce.products.ui.ProductsScreen
import kotlinx.serialization.Serializable

@Serializable
object ProductsRoute

fun NavGraphBuilder.productsNav(
    navHostController: NavHostController
) {
    composable<ProductsRoute> {
        ProductsScreen(
            onProductSelected = { id ->
                navHostController.navigate(ProductDetailsRoute(id))
            },
            onBack = { navHostController.popBackStack() },
            onNavigateToCart = {  },
            onNavigateToFavorites = { navHostController.navigate(FavoritesRoute) }
        )
    }
}