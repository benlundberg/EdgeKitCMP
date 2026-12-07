package com.app.edgekitcmp.features.showcase.login.ui

import com.app.edgekitcmp.core.ui.BaseViewModel
import com.app.edgekitcmp.core.ui.model.event.BaseEvent
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.features.showcase.login.ui.error.LoginUiExceptionHandler
import com.app.edgekitcmp.features.showcase.login.ui.model.LoginUiState
import com.app.edgekitcmp.resources.Res
import com.app.edgekitcmp.resources.login_failed_message
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

class LoginViewModel(
    loginUiExceptionHandler: LoginUiExceptionHandler
) : BaseViewModel<LoginUiState>(
    initialUiState = LoginUiState(),
    exceptionHandler = loginUiExceptionHandler
) {
    fun onEmailChanged(email: String) {
        setState { it.copy(email = it.email.withValue(email)) }
    }

    fun onPasswordChanged(password: String) {
        setState { it.copy(password = it.password.withValue(password)) }
    }

    fun onLogin() {
        val isValid = isInputValid(state.email.value, state.password.value)
        if (!isValid) return

        setState { it.copy(isLoading = true) }

        launch(
            finished = {
                setState { it.copy(isLoading = false) }
            }
        ) {
            delay(1500.milliseconds)

            if (state.email.value == "john.doe@mail.com" && state.password.value == "Test1234") {
                setState { it.copy(loginSuccess = true) }
            } else {
                sendEvent(
                    BaseEvent.ShowError(
                        UiText.Resource(Res.string.login_failed_message)
                    )
                )
            }
        }
    }

    private fun isInputValid(email: String, password: String): Boolean {
        if (email.isEmpty()) {
            setState {
                it.copy(
                    email = it.email.copy(
                        hasError = true,
                        error = UiText.Plain("Please provide a valid e-mail")
                    )
                )
            }
        }

        if (password.isEmpty()) {
            setState {
                it.copy(
                    password = it.password.copy(
                        hasError = true,
                        error = UiText.Plain("Please provide a valid password")
                    )
                )
            }
        }

        return !state.email.hasError && !state.password.hasError
    }
}