package com.app.edgekitcmp.features.showcase.settings.data.local.model

import com.app.edgekitcmp.features.showcase.settings.domain.model.AppLanguage
import com.app.edgekitcmp.features.showcase.settings.domain.model.ThemeMode
import kotlinx.serialization.Serializable

@Serializable
data class SettingsLocalItem(
    val themeMode: String = ThemeMode.System.name,
    val language: String = AppLanguage.System.name
)
