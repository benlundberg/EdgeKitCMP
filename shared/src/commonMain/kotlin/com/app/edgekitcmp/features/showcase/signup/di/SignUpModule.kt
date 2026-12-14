package com.app.edgekitcmp.features.showcase.signup.di

import com.app.edgekitcmp.features.showcase.signup.ui.SignUpViewModel
import com.app.edgekitcmp.features.showcase.signup.ui.error.SignUpUiExceptionHandler
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val signUpModule = module {
    viewModelOf(::SignUpViewModel)
    singleOf(::SignUpUiExceptionHandler)
}

