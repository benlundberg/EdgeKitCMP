package com.app.edgekitcmp.features.showcase.signup.ui

import com.app.edgekitcmp.core.ui.BaseViewModel
import com.app.edgekitcmp.core.ui.model.input.base.UiInputField
import com.app.edgekitcmp.core.ui.model.input.base.validate
import com.app.edgekitcmp.features.showcase.signup.ui.error.SignUpUiExceptionHandler
import com.app.edgekitcmp.features.showcase.signup.ui.model.SignUpUiState

class SignUpViewModel(
    signUpUiExceptionHandler: SignUpUiExceptionHandler
) : BaseViewModel<SignUpUiState>(
    initialUiState = SignUpUiState(),
    exceptionHandler = signUpUiExceptionHandler
) {
    fun onFieldChange(source: UiInputField, value: Any) {
        setState {
            it.copy(
                fields = state.fields.map { field ->
                    if (field == source) {
                        field.withValue(value).validate()
                    } else {
                        field
                    }
                }
            )
        }
    }

    fun onAcceptTermsChanged(isChecked: Boolean) {
        setState { it.copy(isTermsAndConditionsAccepted = isChecked) }
    }

    fun onSignUp() {
        setState { it.copy(fields = it.fields.map { field -> field.validate() }) }
        if (state.fields.any { it.hasError }) return
    }
}