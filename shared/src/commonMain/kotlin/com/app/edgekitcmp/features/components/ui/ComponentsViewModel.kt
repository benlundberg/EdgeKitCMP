package com.app.edgekitcmp.features.components.ui

import com.app.edgekitcmp.core.ui.BaseViewModel
import com.app.edgekitcmp.core.ui.model.UiDropdownItemModel
import com.app.edgekitcmp.features.components.ui.model.ComponentsUiState

class ComponentsViewModel : BaseViewModel<ComponentsUiState>(ComponentsUiState()) {

    fun onTextFieldChanged(text: String) {
        setState {
            it.copy(
                textField = it.textField.copy(
                    text = text
                )
            )
        }
    }

    fun onPasswordChanged(text: String) {
        setState {
            it.copy(
                passwordField = it.passwordField.copy(
                    text = text
                )
            )
        }
    }

    fun onSearchTextFieldChanged(text: String) {
        setState {
            it.copy(
                searchField = it.searchField.copy(
                    text = text
                )
            )
        }
    }

    fun onDropdownSelected(item: UiDropdownItemModel) {
        setState {
            it.copy(
                dropDrown = it.dropDrown.copy(
                    selectedItem = item
                )
            )
        }
    }

    fun onFilterDropdownSelected(item: UiDropdownItemModel?) {
        setState {
            it.copy(
                filterDropDrown = it.filterDropDrown.copy(
                    selectedItem = item
                )
            )
        }
    }
}