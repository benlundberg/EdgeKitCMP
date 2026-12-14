package com.app.edgekitcmp.core.ui.model.input

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Immutable
import com.app.edgekitcmp.core.ui.model.input.base.UiInputField
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.core.ui.model.validation.Validation

enum class TextFieldType { Default, Password, Search }

@Immutable
data class UiTextFieldModel(
    val maxLength: Int? = null,
    val keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    val type: TextFieldType = TextFieldType.Default,
    override val id: String? = null,
    override val value: String = "",
    override val label: UiText? = null,
    override val placeholder: UiText? = null,
    override val error: UiText? = null,
    override val isMandatory: Boolean = false,
    override val enabled: Boolean = true,
    override val isReadOnly: Boolean = false,
    override val singleLine: Boolean = true,
    override val validations: List<Validation> = emptyList(),
) : UiInputField {

    val isPassword: Boolean
        get() = type == TextFieldType.Password

    override fun withValue(value: Any) = copy(value = value.toString(), error = null)

    override fun withError(error: UiText?) = copy(error = error)
}