package com.app.edgekitcmp.features.showcase.notes.domain

import com.app.edgekitcmp.features.showcase.notes.domain.model.NoteItem
import kotlinx.coroutines.flow.StateFlow

interface NotesRepository {
    val notes: StateFlow<List<NoteItem>>

    suspend fun addNote(note: NoteItem): Int?
    suspend fun deleteNote(id: Int)
    fun deleteNotes(ids: List<Int>)
    suspend fun getNote(id: Int): NoteItem?
}