package com.app.edgekitcmp.features.showcase.login.ui.model

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import com.app.edgekitcmp.core.ui.model.ViewState
import com.app.edgekitcmp.core.ui.model.input.TextFieldType
import com.app.edgekitcmp.core.ui.model.input.UiTextFieldModel
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.resources.Res
import com.app.edgekitcmp.resources.gen_email
import com.app.edgekitcmp.resources.gen_password

data class LoginUiState(
    val isLoading: Boolean = false,
    val loginSuccess: Boolean = false,
    val email: UiTextFieldModel = UiTextFieldModel(
        label = UiText.Resource(Res.string.gen_email),
        keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Email),
        isMandatory = true
    ),
    val password: UiTextFieldModel = UiTextFieldModel(
        label = UiText.Resource(Res.string.gen_password),
        keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Password),
        type = TextFieldType.Password,
        isMandatory = true
    )
) : ViewState