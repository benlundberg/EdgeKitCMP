package com.app.edgekitcmp.features.showcase.search.ui.model

import com.app.edgekitcmp.core.ui.model.input.TextFieldType
import com.app.edgekitcmp.core.ui.model.input.UiTextFieldModel
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.resources.Res
import com.app.edgekitcmp.resources.search_placeholder

data class SearchUiState(
    val isLoading: Boolean = false,
    val searchField: UiTextFieldModel = UiTextFieldModel(
        placeholder = UiText.Resource(Res.string.search_placeholder),
        type = TextFieldType.Search
    ),
    val items: List<UiProductItem> = emptyList()
)