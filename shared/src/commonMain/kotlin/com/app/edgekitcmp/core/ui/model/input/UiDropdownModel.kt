package com.app.edgekitcmp.core.ui.model.input

import androidx.compose.runtime.Immutable
import com.app.edgekitcmp.core.ui.model.input.base.UiInputField
import com.app.edgekitcmp.core.ui.model.text.UiText

@Immutable
data class UiDropdownModel(
    val selectedItem: UiDropdownItemModel? = null,
    val items: List<UiDropdownItemModel>,
    override val value: String = "",
    override val label: UiText? = null,
    override val placeholder: UiText? = null,
    override val error: UiText? = null,
    override val hasError: Boolean = false,
    override val isMandatory: Boolean = false,
    override val enabled: Boolean = true,
    override val isReadyOnly: Boolean = false,
    override val singleLine: Boolean = true,
) : UiInputField {

    override fun withValue(value: Any?): UiInputField = copy(
        selectedItem = value as? UiDropdownItemModel,
        hasError = false,
        error = null
    )
}

@Immutable
data class UiDropdownItemModel(
    val id: String,
    val text: UiText,
    val tag: Any? = null
)