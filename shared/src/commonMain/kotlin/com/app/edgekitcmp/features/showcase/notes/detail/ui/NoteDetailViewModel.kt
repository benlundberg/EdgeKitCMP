package com.app.edgekitcmp.features.showcase.notes.detail.ui

import androidx.lifecycle.SavedStateHandle
import androidx.navigation.toRoute
import com.app.edgekitcmp.core.ui.BaseViewModel
import com.app.edgekitcmp.features.showcase.notes.detail.ui.error.NoteDetailUiExceptionHandler
import com.app.edgekitcmp.features.showcase.notes.detail.ui.model.NoteDetailUiEvent
import com.app.edgekitcmp.features.showcase.notes.detail.ui.model.NoteDetailUiState
import com.app.edgekitcmp.features.showcase.notes.domain.NotesRepository
import com.app.edgekitcmp.features.showcase.notes.domain.model.NoteItem
import com.app.edgekitcmp.features.showcase.notes.ui.nav.NoteDetailRoute
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.DayOfWeekNames
import kotlinx.datetime.format.MonthNames
import kotlinx.datetime.format.Padding
import kotlinx.datetime.format.char
import kotlinx.datetime.number
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.Instant

class NoteDetailViewModel(
    savedStateHandle: SavedStateHandle,
    noteDetailUiExceptionHandler: NoteDetailUiExceptionHandler,
    private val notesRepository: NotesRepository
) : BaseViewModel<NoteDetailUiState>(
    initialUiState = NoteDetailUiState(isLoading = true),
    exceptionHandler = noteDetailUiExceptionHandler
) {
    private val noteId = savedStateHandle.toRoute<NoteDetailRoute>().id
    private var noteItem: NoteItem = NoteItem()

    init {
        launch(
            finished = {
                setState { it.copy(isLoading = false) }
            }
        ) {
            // Get note or create a new one
            noteItem = noteId?.let { notesRepository.getNote(noteId) } ?: NoteItem()

            // Set state with text from note
            setState {
                it.copy(
                    titleField = it.titleField.copy(
                        value = noteItem.title
                    ),
                    noteField = it.noteField.copy(
                        value = noteItem.content
                    )
                )
            }
        }
    }

    fun onTitleChanged(title: String) {
        setState {
            it.copy(
                titleField = it.titleField.withValue(title)
            )
        }
    }

    fun onNoteChanged(note: String) {
        setState {
            it.copy(
                noteField = it.noteField.withValue(note)
            )
        }
    }

    fun onSave() {
        launch(
            finished = { setState { it.copy(isSaving = false) } }
        ) {
            val noteId = notesRepository.addNote(
                noteItem.copy(
                    title = state.titleField.value,
                    content = state.noteField.value
                )
            )
            noteItem = noteItem.copy(id = noteId)

            val now = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).format(noteFormat)
            setState {
                it.copy(
                    changedAt = now
                )
            }
        }
    }

    fun onDelete() {
        launch {
            noteItem.id?.let { notesRepository.deleteNote(it) }
            sendEvent(NoteDetailUiEvent.NoteDeleted)
        }
    }
}

private val noteFormat = LocalDateTime.Format {
    hour(); char(':'); minute()
    char(' ')
    dayOfWeek(DayOfWeekNames.ENGLISH_ABBREVIATED)
    char(' ')
    day(Padding.NONE)
    char(' ')
    monthName(MonthNames.ENGLISH_ABBREVIATED)
    char(' ')
    year()
}
