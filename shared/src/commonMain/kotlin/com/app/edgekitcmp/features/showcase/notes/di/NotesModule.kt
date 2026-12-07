package com.app.edgekitcmp.features.showcase.notes.di

import com.app.edgekitcmp.features.showcase.notes.data.local.source.NotesLocalDataSource
import com.app.edgekitcmp.features.showcase.notes.data.local.source.NotesLocalDataSourceImpl
import com.app.edgekitcmp.features.showcase.notes.data.source.NotesRepositoryImpl
import com.app.edgekitcmp.features.showcase.notes.detail.ui.NoteDetailViewModel
import com.app.edgekitcmp.features.showcase.notes.detail.ui.error.NoteDetailUiExceptionHandler
import com.app.edgekitcmp.features.showcase.notes.domain.NotesRepository
import com.app.edgekitcmp.features.showcase.notes.ui.NotesViewModel
import com.app.edgekitcmp.features.showcase.notes.ui.error.NotesUiExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val notesModule = module {
    singleOf(::NotesUiExceptionHandler)
    viewModelOf(::NotesViewModel)
    singleOf(::NotesRepositoryImpl) bind NotesRepository::class
    single {
        NotesLocalDataSourceImpl(
            appDatabase = get(),
            scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
        )
    } bind NotesLocalDataSource::class
    viewModelOf(::NoteDetailViewModel)
    singleOf(::NoteDetailUiExceptionHandler)
}