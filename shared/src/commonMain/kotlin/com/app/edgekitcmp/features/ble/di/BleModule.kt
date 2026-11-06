package com.app.edgekitcmp.features.ble.di

import com.app.edgekitcmp.features.ble.ui.BleViewModel
import com.app.edgekitcmp.features.ble.ui.error.BleUiExceptionHandler
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val bleModule = module {
    viewModelOf(::BleViewModel)
    singleOf(::BleUiExceptionHandler)
}