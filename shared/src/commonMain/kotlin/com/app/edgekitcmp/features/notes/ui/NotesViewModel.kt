package com.app.edgekitcmp.features.notes.ui

import com.app.edgekitcmp.core.ui.BaseViewModel
import com.app.edgekitcmp.features.notes.ui.error.NotesUiExceptionHandler
import com.app.edgekitcmp.features.notes.ui.model.NotesUiState

class NotesViewModel(
    notesUiExceptionHandler: NotesUiExceptionHandler
) : BaseViewModel<NotesUiState>(
    initialUiState = NotesUiState(),
    exceptionHandler = notesUiExceptionHandler
) {

    
}