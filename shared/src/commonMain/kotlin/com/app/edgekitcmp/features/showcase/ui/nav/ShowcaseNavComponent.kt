package com.app.edgekitcmp.features.showcase.ui.nav

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.app.edgekitcmp.features.showcase.ble.ui.nav.BleRoute
import com.app.edgekitcmp.features.showcase.ble.ui.nav.bleNav
import com.app.edgekitcmp.features.showcase.login.ui.nav.LoginRoute
import com.app.edgekitcmp.features.showcase.login.ui.nav.loginNav
import com.app.edgekitcmp.features.showcase.notes.ui.nav.NotesRoute
import com.app.edgekitcmp.features.showcase.notes.ui.nav.notesNav
import com.app.edgekitcmp.features.showcase.search.ui.nav.SearchRoute
import com.app.edgekitcmp.features.showcase.search.ui.nav.searchNav
import com.app.edgekitcmp.features.showcase.settings.ui.nav.SettingsRoute
import com.app.edgekitcmp.features.showcase.settings.ui.nav.settingsNav
import com.app.edgekitcmp.features.showcase.signup.ui.nav.SignUpRoute
import com.app.edgekitcmp.features.showcase.signup.ui.nav.signUpNav
import com.app.edgekitcmp.features.showcase.ui.ShowcaseScreen
import com.app.edgekitcmp.features.showcase.ui.model.UiShowcaseScenarioType
import kotlinx.serialization.Serializable

@Serializable
object ShowcaseRoute

fun NavGraphBuilder.showcaseNav(navHostController: NavHostController) {
    // Register sub nav components
    loginNav(navHostController)
    settingsNav(navHostController)
    searchNav(navHostController)
    notesNav(navHostController)
    signUpNav(navHostController)
    bleNav(navHostController)

    this.composable<ShowcaseRoute> {
        ShowcaseScreen(
            onScenarioClicked = { scenarioType ->
                when (scenarioType) {
                    UiShowcaseScenarioType.Login -> navHostController.navigate(LoginRoute)
                    UiShowcaseScenarioType.Settings -> navHostController.navigate(SettingsRoute)
                    UiShowcaseScenarioType.Search -> navHostController.navigate(SearchRoute)
                    UiShowcaseScenarioType.Notes -> navHostController.navigate(NotesRoute)
                    UiShowcaseScenarioType.SignUp -> navHostController.navigate(SignUpRoute)
                    UiShowcaseScenarioType.Bluetooth -> navHostController.navigate(BleRoute)
                }
            }
        )
    }
}