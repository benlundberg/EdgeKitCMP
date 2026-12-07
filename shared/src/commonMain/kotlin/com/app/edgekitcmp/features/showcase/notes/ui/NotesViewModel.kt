package com.app.edgekitcmp.features.showcase.notes.ui

import com.app.edgekitcmp.core.ui.BaseViewModel
import com.app.edgekitcmp.features.showcase.notes.domain.NotesRepository
import com.app.edgekitcmp.features.showcase.notes.ui.error.NotesUiExceptionHandler
import com.app.edgekitcmp.features.showcase.notes.ui.mapper.asUiModel
import com.app.edgekitcmp.features.showcase.notes.ui.model.NotesUiState

class NotesViewModel(
    notesUiExceptionHandler: NotesUiExceptionHandler,
    private val notesRepository: NotesRepository
) : BaseViewModel<NotesUiState>(
    initialUiState = NotesUiState(),
    exceptionHandler = notesUiExceptionHandler
) {
    init {
        notesRepository.notes.collectToState { notes ->
            copy(notes = notes.map { it.asUiModel() })
        }
    }

    fun onNoteSelected(id: Int) = setState {
        it.copy(notes = it.notes.map { note -> if (note.id == id) note.copy(isSelected = !note.isSelected) else note })
    }

    fun onClearSelection() = setState {
        it.copy(notes = it.notes.map { note -> note.copy(isSelected = false) })
    }

    fun onDeleteSelected() {
        val ids = stateFlow.value.notes.filter { it.isSelected }.mapNotNull { it.id }
        launch {
            notesRepository.deleteNotes(ids)
        }
    }
}