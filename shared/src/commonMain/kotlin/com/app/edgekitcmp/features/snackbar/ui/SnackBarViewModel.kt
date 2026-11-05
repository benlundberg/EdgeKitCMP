package com.app.edgekitcmp.features.snackbar.ui

import com.app.edgekitcmp.features.snackbar.ui.model.SnackBarUiState
import com.app.edgekitcmp.core.ui.BaseViewModel
import com.app.edgekitcmp.core.ui.component.snackbar.SnackBarType
import com.app.edgekitcmp.core.ui.model.event.BaseEvent
import com.app.edgekitcmp.core.ui.model.text.UiText

class SnackBarViewModel : BaseViewModel<SnackBarUiState>(SnackBarUiState()) {

    fun onShowSnackBar(type: SnackBarType) {
        val event = when (type) {
            SnackBarType.INFO -> BaseEvent.ShowMessage(
                UiText.Plain("This is an info message"),
                type = SnackBarType.INFO
            )

            SnackBarType.ERROR -> BaseEvent.ShowError(UiText.Plain("This is an error message"))
            SnackBarType.SUCCESS -> BaseEvent.ShowSuccess(UiText.Plain("This is a success message"))
            SnackBarType.WARNING -> BaseEvent.ShowMessage(
                UiText.Plain("This is a warning message"),
                type = SnackBarType.WARNING
            )
        }

        sendEvent(event)
    }
}