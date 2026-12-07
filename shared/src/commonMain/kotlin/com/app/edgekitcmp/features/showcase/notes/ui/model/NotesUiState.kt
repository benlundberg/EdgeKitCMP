package com.app.edgekitcmp.features.showcase.notes.ui.model

data class NotesUiState(
    val isLoading: Boolean = false,
    val notes: List<UiNoteItem> = emptyList()
)