package com.app.edgekitcmp.features.ecommerce.products.details.ui.nav

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.app.edgekitcmp.features.ecommerce.products.details.ui.ProductDetailsScreen
import kotlinx.serialization.Serializable

@Serializable
data class ProductDetailsRoute(val id: Int)

fun NavGraphBuilder.productDetailsNav(
    navHostController: NavHostController
) {
    composable<ProductDetailsRoute> {
        ProductDetailsScreen(
            onBack = { navHostController.popBackStack() },
            onNavigateToCart = {  }
        )
    }
}