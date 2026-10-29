package com.app.edgekitcmp.core.ui.model

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Immutable

enum class TextFieldType { Default, Password, Search }

@Immutable
data class UiTextFieldModel(
    val text: String = "",
    val label: UiText? = null,
    val placeholder: UiText? = null,
    val maxLength: Int? = null,
    val keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    val isMandatory: Boolean = false,
    val errorText: String? = null,
    val hasError: Boolean = false,
    val type: TextFieldType = TextFieldType.Default
) {
    val isPassword: Boolean
        get() = type == TextFieldType.Password
}