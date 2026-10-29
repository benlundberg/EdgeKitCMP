package com.app.edgekitcmp.features.components.ui.model

import com.app.edgekitcmp.core.ui.model.TextFieldType
import com.app.edgekitcmp.core.ui.model.UiDropdownItemModel
import com.app.edgekitcmp.core.ui.model.UiDropdownModel
import com.app.edgekitcmp.core.ui.model.UiText
import com.app.edgekitcmp.core.ui.model.UiTextFieldModel

data class ComponentsUiState(
    val textField: UiTextFieldModel = UiTextFieldModel(
        label = UiText.Plain("Title"),
    ),
    val passwordField: UiTextFieldModel = UiTextFieldModel(
        type = TextFieldType.Password,
        label = UiText.Plain("Password")
    ),
    val searchField: UiTextFieldModel = UiTextFieldModel(
        type = TextFieldType.Search,
        placeholder = UiText.Plain("Search...")
    ),
    val dropDrown: UiDropdownModel = UiDropdownModel(
        model = UiTextFieldModel(
            label = UiText.Plain("Drop down")
        ),
        items = listOf(
            UiDropdownItemModel(
                id = "1",
                text = UiText.Plain("Item 1")
            ),
            UiDropdownItemModel(
                id = "2",
                text = UiText.Plain("Item 2")
            ),
            UiDropdownItemModel(
                id = "3",
                text = UiText.Plain("Item 3")
            )
        )
    ),
    val filterDropDrown: UiDropdownModel = UiDropdownModel(
        model = UiTextFieldModel(
            label = UiText.Plain("Filter drop down")
        ),
        items = listOf(
            UiDropdownItemModel(
                id = "1",
                text = UiText.Plain("Item 1")
            ),
            UiDropdownItemModel(
                id = "2",
                text = UiText.Plain("Item 2")
            ),
            UiDropdownItemModel(
                id = "3",
                text = UiText.Plain("Item 3")
            ),
            UiDropdownItemModel(
                id = "4",
                text = UiText.Plain("Item 4")
            ),
            UiDropdownItemModel(
                id = "5",
                text = UiText.Plain("Item 5")
            ),
            UiDropdownItemModel(
                id = "6",
                text = UiText.Plain("Item 6")
            ),
            UiDropdownItemModel(
                id = "7",
                text = UiText.Plain("Item 7")
            ),
        )
    )
)