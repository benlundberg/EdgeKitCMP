package com.app.edgekitcmp.core.ui.model

import com.app.edgekitcmp.core.ui.component.snackbar.SnackBarType

sealed class BaseEvent() : OneTimeEvent {
    data class ShowMessage(val message: UiText, val type: SnackBarType) : BaseEvent()
    data class ShowError(val message: UiText) : BaseEvent()
    data class ShowSuccess(val message: UiText) : BaseEvent()
}