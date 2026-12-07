package com.app.edgekitcmp.features.showcase.login.di

import com.app.edgekitcmp.features.showcase.login.ui.LoginViewModel
import com.app.edgekitcmp.features.showcase.login.ui.error.LoginUiExceptionHandler
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val loginModule = module {
    viewModelOf(::LoginViewModel)
    singleOf(::LoginUiExceptionHandler)
}