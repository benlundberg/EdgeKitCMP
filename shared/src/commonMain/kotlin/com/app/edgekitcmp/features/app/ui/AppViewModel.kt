package com.app.edgekitcmp.features.app.ui

import com.app.edgekitcmp.core.permission.PermissionProvider
import com.app.edgekitcmp.core.permission.model.Permission
import com.app.edgekitcmp.features.app.ui.model.AppUiState
import com.app.edgekitcmp.features.showcase.settings.domain.SettingsRepository
import com.app.edgekitcmp.core.ui.BaseViewModel
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

class AppViewModel(
    settingsRepository: com.app.edgekitcmp.features.showcase.settings.domain.SettingsRepository,
    permissionProvider: PermissionProvider
) : BaseViewModel<AppUiState>(AppUiState(settingsRepository.settings.value.themeMode, settingsRepository.settings.value.appLanguage)) {

    init {
        launch {
            permissionProvider.requestPermission(Permission.Notifications)
        }

        settingsRepository.settings
            .map { it.themeMode to it.appLanguage }
            .distinctUntilChanged()
            .collectToState { state -> copy(themeMode = state.first, appLanguage = state.second) }
    }
}