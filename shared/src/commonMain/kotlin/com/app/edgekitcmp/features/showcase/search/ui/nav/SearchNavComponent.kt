package com.app.edgekitcmp.features.showcase.search.ui.nav

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.app.edgekitcmp.features.showcase.search.ui.SearchScreen
import kotlinx.serialization.Serializable

@Serializable
object SearchRoute

fun NavGraphBuilder.searchNav(navHostController: NavHostController) {
    this.composable<SearchRoute> {
        SearchScreen(
            onBack = { navHostController.navigateUp() }
        )
    }
}