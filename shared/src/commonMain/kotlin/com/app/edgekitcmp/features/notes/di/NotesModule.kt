package com.app.edgekitcmp.features.notes.di

import com.app.edgekitcmp.features.notes.ui.NotesViewModel
import com.app.edgekitcmp.features.notes.ui.error.NotesUiExceptionHandler
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val notesModule = module {
    singleOf(::NotesUiExceptionHandler)
    viewModelOf(::NotesViewModel)
}

