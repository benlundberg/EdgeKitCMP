package com.app.edgekitcmp.features.notes.ui.model

import com.app.edgekitcmp.core.ui.model.ViewState

data class NotesUiState(
    val isLoading: Boolean = false,
    val notes: List<UiNotesItem> = emptyList(),
    val tags: List<String> = emptyList()
) : ViewState