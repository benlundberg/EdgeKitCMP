package com.app.edgekitcmp.features.showcase.notes.detail.ui.model

import com.app.edgekitcmp.core.ui.model.event.OneTimeEvent

sealed class NoteDetailUiEvent : OneTimeEvent {
    object NoteDeleted : NoteDetailUiEvent()
}