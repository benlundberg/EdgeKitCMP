package com.app.edgekitcmp.core.ui.model.input.base

import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.core.ui.model.validation.Validation
import com.app.edgekitcmp.resources.Res
import com.app.edgekitcmp.resources.gen_field_required

interface UiInputField {
    val id: String?
    val value: String
    val label: UiText?
    val placeholder: UiText?
    val error: UiText?
    val hasError: Boolean get() = error != null
    val isMandatory: Boolean
    val enabled: Boolean
    val isReadOnly: Boolean
    val singleLine: Boolean
    val validations: List<Validation>

    fun withValue(value: Any): UiInputField
    fun withError(error: UiText?): UiInputField
}

fun UiInputField.validate() = withError(
    when {
        value.isBlank() ->
            if (isMandatory) UiText.Resource(Res.string.gen_field_required) else null

        else -> validations.firstOrNull { !it.isValid(value) }?.message
    }
)