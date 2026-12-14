package com.app.edgekitcmp.core.ui.model.input

import androidx.compose.runtime.Immutable
import com.app.edgekitcmp.core.ui.model.input.base.UiInputField
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.core.ui.model.validation.Validation

@Immutable
data class UiDropdownModel(
    val selectedItem: UiDropdownItemModel? = null,
    val items: List<UiDropdownItemModel>,
    override val id: String? = null,
    override val value: String = "",
    override val label: UiText? = null,
    override val placeholder: UiText? = null,
    override val error: UiText? = null,
    override val isMandatory: Boolean = false,
    override val enabled: Boolean = true,
    override val isReadOnly: Boolean = false,
    override val singleLine: Boolean = true,
    override val validations: List<Validation> = emptyList()
) : UiInputField {

    override fun withValue(value: Any) = copy(
        selectedItem = value as? UiDropdownItemModel,
        error = null
    )

    override fun withError(error: UiText?) = copy(error = error)
}

@Immutable
data class UiDropdownItemModel(
    val id: String,
    val text: UiText,
    val tag: Any? = null
)