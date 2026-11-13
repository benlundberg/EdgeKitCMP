package com.app.edgekitcmp.features.components.ui

import com.app.edgekitcmp.core.ui.BaseViewModel
import com.app.edgekitcmp.core.ui.model.input.UiDropdownItemModel
import com.app.edgekitcmp.core.ui.model.input.UiPhonePrefixModel
import com.app.edgekitcmp.core.ui.model.input.base.UiInputField
import com.app.edgekitcmp.features.components.ui.model.ComponentsUiState

class ComponentsViewModel : BaseViewModel<ComponentsUiState>(ComponentsUiState()) {
    fun onFieldChange(source: UiInputField, value: Any?) {
        setState {
            it.copy(
                fields = state.fields.map { field ->
                    if (field == source) {
                        field.withValue(value)
                    } else {
                        field
                    }
                }
            )
        }
    }
}