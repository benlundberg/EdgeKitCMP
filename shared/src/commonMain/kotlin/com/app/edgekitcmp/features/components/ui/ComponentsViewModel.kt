package com.app.edgekitcmp.features.components.ui

import com.app.edgekitcmp.core.ui.BaseViewModel
import com.app.edgekitcmp.core.ui.model.input.UiDropdownItemModel
import com.app.edgekitcmp.core.ui.model.input.UiPhonePrefixModel
import com.app.edgekitcmp.features.components.ui.model.ComponentsUiState

class ComponentsViewModel : BaseViewModel<ComponentsUiState>(ComponentsUiState()) {

    fun onTextFieldChanged(text: String) {
        setState {
            it.copy(
                textField = it.textField.copy(
                    value = text
                )
            )
        }
    }

    fun onEditFieldChanged(text: String) {
        setState {
            it.copy(
                editField = it.editField.copy(
                    value = text
                )
            )
        }
    }

    fun onPasswordChanged(text: String) {
        setState {
            it.copy(
                passwordField = it.passwordField.copy(
                    value = text
                )
            )
        }
    }

    fun onSearchTextFieldChanged(text: String) {
        setState {
            it.copy(
                searchField = it.searchField.copy(
                    value = text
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

    fun onDateSelected(date: Long?) {
        setState {
            it.copy(
                datePicker = it.datePicker.copy(
                    selectedDate = date
                )
            )
        }
    }

    fun onPrefixChanged(model: UiPhonePrefixModel) {
        setState {
            it.copy(
                phoneField = it.phoneField.copy(
                    prefixModel = model
                )
            )
        }
    }

    fun onPhoneNumberChanged(phoneNumber: String) {
        setState {
            it.copy(
                phoneField = it.phoneField.copy(
                    value = phoneNumber
                )
            )
        }
    }

    fun onTimeSelected(hour: Int, minute: Int) {
        setState {
            it.copy(
                timeField = it.timeField.copy(
                    selectedHour = hour,
                    selectedMinute = minute
                )
            )
        }
    }
}