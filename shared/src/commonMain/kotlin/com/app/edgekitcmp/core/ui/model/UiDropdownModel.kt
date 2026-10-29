package com.app.edgekitcmp.core.ui.model

import androidx.compose.runtime.Immutable

@Immutable
data class UiDropdownModel(
    val model: UiTextFieldModel,
    val items: List<UiDropdownItemModel>,
    val selectedItem: UiDropdownItemModel? = null
)

@Immutable
data class UiDropdownItemModel(
    val id: String,
    val text: UiText
)