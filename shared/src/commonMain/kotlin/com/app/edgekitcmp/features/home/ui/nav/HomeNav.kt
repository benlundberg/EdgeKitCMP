package com.app.edgekitcmp.features.home.ui.nav

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.app.edgekitcmp.features.ble.ui.nav.BleRoute
import com.app.edgekitcmp.features.components.ui.nav.ComponentsRoute
import com.app.edgekitcmp.features.ecommerce.products.ui.nav.ProductsRoute
import com.app.edgekitcmp.features.home.ui.HomeScreen
import com.app.edgekitcmp.features.home.ui.model.UiHomeOptionType
import com.app.edgekitcmp.features.notes.ui.nav.NotesRoute
import com.app.edgekitcmp.features.settings.ui.nav.SettingsRoute
import com.app.edgekitcmp.features.snackbar.ui.nav.SnackBarRoute
import kotlinx.serialization.Serializable

@Serializable
object HomeRoute

fun NavGraphBuilder.homeNav(
    navHostController: NavHostController
) {
    composable<HomeRoute> {
        HomeScreen(
            onOptionClick = {
                when (it) {
                    UiHomeOptionType.Ecommerce -> {
                        navHostController.navigate(ProductsRoute)
                    }

                    UiHomeOptionType.Settings -> {
                        navHostController.navigate(SettingsRoute)
                    }

                    UiHomeOptionType.Snackbar -> {
                        navHostController.navigate(SnackBarRoute)
                    }

                    UiHomeOptionType.Components -> {
                        navHostController.navigate(ComponentsRoute)
                    }

                    UiHomeOptionType.Ble -> {
                        navHostController.navigate(BleRoute)
                    }

                    UiHomeOptionType.Notes -> {
                        navHostController.navigate(NotesRoute)
                    }
                }
            }
        )
    }
}

