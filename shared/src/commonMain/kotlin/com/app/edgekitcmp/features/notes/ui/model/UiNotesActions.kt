package com.app.edgekitcmp.features.notes.ui.model

data class UiNotesActions(
    val onNoteClicked: (Int) -> Unit,
    val onSearchClicked: () -> Unit,
    val onTextNoteClicked: () -> Unit,
)