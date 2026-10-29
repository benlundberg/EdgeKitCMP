package com.app.edgekitcmp.features.components.di

import com.app.edgekitcmp.features.components.ui.ComponentsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val componentsModule = module {
    viewModelOf(::ComponentsViewModel)
}
