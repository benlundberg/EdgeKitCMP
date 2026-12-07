package com.app.edgekitcmp.features.showcase.notes.data.source

import com.app.edgekitcmp.features.showcase.notes.data.local.source.NotesLocalDataSource
import com.app.edgekitcmp.features.showcase.notes.domain.NotesRepository
import com.app.edgekitcmp.features.showcase.notes.domain.model.NoteItem
import kotlinx.coroutines.flow.StateFlow
import kotlin.Int

class NotesRepositoryImpl(
    private val notesLocalDataSource: NotesLocalDataSource
) : NotesRepository {

    override val notes: StateFlow<List<NoteItem>> = notesLocalDataSource.notes

    override suspend fun addNote(note: NoteItem): Int? = notesLocalDataSource.insertNote(noteItem = note)

    override suspend fun deleteNote(id: Int) = notesLocalDataSource.deleteNote(id)

    override fun deleteNotes(ids: List<Int>) = notesLocalDataSource.deleteNotes(ids)

    override suspend fun getNote(id: Int): NoteItem? = notesLocalDataSource.getNote(id)
}