package com.app.edgekitcmp.features.showcase.notes.data.local.source

import com.app.edgekitcmp.features.showcase.notes.domain.model.NoteItem
import kotlinx.coroutines.flow.StateFlow

interface NotesLocalDataSource {

    val notes: StateFlow<List<NoteItem>>

    suspend fun insertNote(noteItem: NoteItem): Int?
    suspend fun deleteNote(id: Int)
    fun deleteNotes(ids: List<Int>)
    suspend fun getNote(id: Int): NoteItem?
}