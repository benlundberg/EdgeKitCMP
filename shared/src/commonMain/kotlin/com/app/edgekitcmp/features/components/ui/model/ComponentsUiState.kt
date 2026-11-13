package com.app.edgekitcmp.features.components.ui.model

import com.app.edgekitcmp.core.ui.locale.LocalAppLocale
import com.app.edgekitcmp.core.ui.model.input.TextFieldType
import com.app.edgekitcmp.core.ui.model.input.UiDatePickerModel
import com.app.edgekitcmp.core.ui.model.input.UiDropdownItemModel
import com.app.edgekitcmp.core.ui.model.input.UiDropdownModel
import com.app.edgekitcmp.core.ui.model.input.UiPhoneFieldModel
import com.app.edgekitcmp.core.ui.model.input.UiPhonePrefixModel
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.core.ui.model.input.UiTextFieldModel
import com.app.edgekitcmp.core.ui.model.input.UiTimePickerModel
import com.app.edgekitcmp.core.ui.model.input.base.UiInputField
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atStartOfDayIn
import kotlinx.datetime.toLocalDateTime
import kotlinx.datetime.todayIn
import kotlin.time.Clock

data class ComponentsUiState(
    val fields: List<UiInputField> = listOf(
        UiTextFieldModel(
            label = UiText.Plain("Title"),
        ),
        UiTextFieldModel(
            type = TextFieldType.Password,
            label = UiText.Plain("Password")
        ),
        UiTextFieldModel(
            type = TextFieldType.Search,
            placeholder = UiText.Plain("Search...")
        ),
        UiDropdownModel(
            label = UiText.Plain("Drop down"),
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
            ),
            isReadyOnly = true
        ),
        UiDropdownModel(
            label = UiText.Plain("Filter drop down"),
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
                )
            )
        ),
        UiDatePickerModel(
            selectedDate = null,
            label = UiText.Plain("Date"),
            minDate = Clock.System.todayIn(TimeZone.currentSystemDefault())
                .atStartOfDayIn(TimeZone.currentSystemDefault())
                .toEpochMilliseconds(),
        ),
        UiTextFieldModel(
            label = UiText.Plain("Edit"),
            singleLine = false
        ),
        UiPhoneFieldModel(
            label = UiText.Plain("Phone number"),
            prefixModel = UiPhoneFieldModel.findByCode(LocalAppLocale.currentCountryCode)
                ?: UiPhoneFieldModel.defaultPrefix
        ),
        UiTimePickerModel(
            selectedHour = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).hour,
            selectedMinute = Clock.System.now()
                .toLocalDateTime(TimeZone.currentSystemDefault()).minute,
            label = UiText.Plain("Select time")
        )
    )
)