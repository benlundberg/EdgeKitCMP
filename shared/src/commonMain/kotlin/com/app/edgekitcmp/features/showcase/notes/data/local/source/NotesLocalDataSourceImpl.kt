package com.app.edgekitcmp.features.showcase.notes.data.local.source

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.app.edgekitcmp.db.AppDatabase
import com.app.edgekitcmp.features.showcase.notes.data.local.mapper.asDomainModel
import com.app.edgekitcmp.features.showcase.notes.domain.model.NoteItem
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.withContext
import kotlin.time.Clock

class NotesLocalDataSourceImpl(
    appDatabase: AppDatabase,
    scope: CoroutineScope
) : NotesLocalDataSource {

    private val queries = appDatabase.noteEntityQueries

    override val notes: StateFlow<List<NoteItem>> = queries.allNotes()
        .asFlow()
        .mapToList(Dispatchers.IO)
        .map { list ->
            list.map { entity -> entity.asDomainModel() }
        }.stateIn(scope, SharingStarted.WhileSubscribed(5000), emptyList())

    override suspend fun insertNote(noteItem: NoteItem): Int? {
        return queries.transactionWithResult {
            if (noteItem.id == null) {
                queries.insertNote(
                    title = noteItem.title,
                    content = noteItem.content,
                    createdAt = Clock.System.now().toEpochMilliseconds()
                )
                queries.lastInsertedId().executeAsOneOrNull()?.toInt()
            } else {
                queries.updateNote(
                    title = noteItem.title,
                    content = noteItem.content,
                    createdAt = Clock.System.now().toEpochMilliseconds(),
                    id = noteItem.id.toLong()
                )
                noteItem.id
            }
        }
    }

    override suspend fun deleteNote(id: Int) {
        return withContext(Dispatchers.IO) { queries.deleteNote(id.toLong()) }
    }

    override fun deleteNotes(ids: List<Int>) {
        if (ids.isEmpty()) return
        queries.transaction {
            ids.chunked(500).forEach { chunk ->
                queries.deleteNotes(chunk.map { it.toLong() })
            }
        }
    }

    override suspend fun getNote(id: Int): NoteItem? {
        return withContext(Dispatchers.IO) {
            queries.noteById(id.toLong()).executeAsOneOrNull()?.asDomainModel()
        }
    }
}