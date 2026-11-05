package com.app.edgekitcmp.core.ui.locale

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidedValue

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
expect object LocalAppLocale {

    val currentCountryCode: String

    @Composable
    infix fun provides(value: String?): ProvidedValue<*>
}