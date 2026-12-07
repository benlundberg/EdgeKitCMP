package com.app.edgekitcmp.features.showcase.settings.ui.model

import com.app.edgekitcmp.core.ui.model.ViewState
import com.app.edgekitcmp.features.showcase.settings.domain.model.AppLanguage
import com.app.edgekitcmp.features.showcase.settings.domain.model.ThemeMode

data class SettingsUiState(
    val themeMode: ThemeMode,
    val appLanguage: AppLanguage
) : ViewState