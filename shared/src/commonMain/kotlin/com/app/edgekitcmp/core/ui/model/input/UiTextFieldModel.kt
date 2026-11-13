package com.app.edgekitcmp.core.ui.model.input

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Immutable
import com.app.edgekitcmp.core.ui.model.input.base.UiInputField
import com.app.edgekitcmp.core.ui.model.text.UiText

enum class TextFieldType { Default, Password, Search }

@Immutable
data class UiTextFieldModel(
    override val value: String = "",
    override val label: UiText? = null,
    override val placeholder: UiText? = null,
    override val error: UiText? = null,
    override val hasError: Boolean = false,
    override val isMandatory: Boolean = false,
    override val enabled: Boolean = true,
    override val isReadyOnly: Boolean = false,
    override val singleLine: Boolean = true,
    val maxLength: Int? = null,
    val keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    val type: TextFieldType = TextFieldType.Default
) : UiInputField {

    val isPassword: Boolean
        get() = type == TextFieldType.Password

    override fun withValue(value: Any?): UiInputField = copy(
        value = (value as? String) ?: "",
        hasError = false,
        error = null
    )
}