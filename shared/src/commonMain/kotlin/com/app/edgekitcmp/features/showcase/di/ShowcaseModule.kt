package com.app.edgekitcmp.features.showcase.di

import com.app.edgekitcmp.features.showcase.ble.di.bleModule
import com.app.edgekitcmp.features.showcase.login.di.loginModule
import com.app.edgekitcmp.features.showcase.notes.di.notesModule
import com.app.edgekitcmp.features.showcase.search.di.searchModule
import com.app.edgekitcmp.features.showcase.settings.di.settingsModule
import com.app.edgekitcmp.features.showcase.signup.di.signUpModule

val showcaseModule = listOf(
    loginModule,
    settingsModule,
    searchModule,
    notesModule,
    signUpModule,
    bleModule
)