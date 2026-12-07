package com.app.edgekitcmp.features.showcase.notes.detail.ui.model

import com.app.edgekitcmp.core.ui.model.input.UiTextFieldModel
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.resources.Res
import com.app.edgekitcmp.resources.note_content_placeholder
import com.app.edgekitcmp.resources.note_title_placeholder
import kotlinx.datetime.LocalDate

data class NoteDetailUiState(
    val isLoading: Boolean = false,
    val titleField: UiTextFieldModel = UiTextFieldModel(
        placeholder = UiText.Resource(Res.string.note_title_placeholder)
    ),
    val noteField: UiTextFieldModel = UiTextFieldModel(
        placeholder = UiText.Resource(Res.string.note_content_placeholder),
        singleLine = false
    ),
    val isSaving: Boolean = false,
    val changedAt: String? = null,
    val saveStatus: UiText? = null
)