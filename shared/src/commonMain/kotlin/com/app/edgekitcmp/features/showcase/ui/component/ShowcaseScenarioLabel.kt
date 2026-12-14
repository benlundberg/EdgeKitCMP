package com.app.edgekitcmp.features.showcase.ui.component

import androidx.compose.runtime.Composable
import com.app.edgekitcmp.features.showcase.ui.model.UiShowcaseScenarioType
import com.app.edgekitcmp.resources.Res
import com.app.edgekitcmp.resources.bluetooth_off_body
import com.app.edgekitcmp.resources.gen_bluetooth
import com.app.edgekitcmp.resources.gen_login
import com.app.edgekitcmp.resources.gen_search
import com.app.edgekitcmp.resources.gen_settings
import com.app.edgekitcmp.resources.login_description
import com.app.edgekitcmp.resources.notes_description
import com.app.edgekitcmp.resources.notes_title
import com.app.edgekitcmp.resources.search_description
import com.app.edgekitcmp.resources.settings_description
import com.app.edgekitcmp.resources.sign_up_description
import com.app.edgekitcmp.resources.sign_up_title
import org.jetbrains.compose.resources.stringResource

@Composable
fun UiShowcaseScenarioType.title(): String = when (this) {
    UiShowcaseScenarioType.Login -> stringResource(Res.string.gen_login)
    UiShowcaseScenarioType.Settings -> stringResource(Res.string.gen_settings)
    UiShowcaseScenarioType.Search -> stringResource(Res.string.gen_search)
    UiShowcaseScenarioType.Notes -> stringResource(Res.string.notes_title)
    UiShowcaseScenarioType.SignUp -> stringResource(Res.string.sign_up_title)
    UiShowcaseScenarioType.Bluetooth -> stringResource(Res.string.gen_bluetooth)
}

@Composable
fun UiShowcaseScenarioType.description(): String = when (this) {
    UiShowcaseScenarioType.Login -> stringResource(Res.string.login_description)
    UiShowcaseScenarioType.Settings -> stringResource(Res.string.settings_description)
    UiShowcaseScenarioType.Search -> stringResource(Res.string.search_description)
    UiShowcaseScenarioType.Notes -> stringResource(Res.string.notes_description)
    UiShowcaseScenarioType.SignUp -> stringResource(Res.string.sign_up_description)
    UiShowcaseScenarioType.Bluetooth -> stringResource(Res.string.gen_bluetooth)
}