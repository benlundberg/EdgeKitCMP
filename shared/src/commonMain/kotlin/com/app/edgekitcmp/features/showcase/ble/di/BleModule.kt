package com.app.edgekitcmp.features.showcase.ble.di

import com.app.edgekitcmp.features.showcase.ble.scanning.ui.ScanningViewModel
import com.app.edgekitcmp.features.showcase.ble.scanning.ui.error.ScanningUiExceptionHandler
import com.app.edgekitcmp.features.showcase.ble.ui.BleViewModel
import com.app.edgekitcmp.features.showcase.ble.ui.error.BleUiExceptionHandler
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val bleModule = module {
    viewModelOf(::BleViewModel)
    singleOf(::BleUiExceptionHandler)

    viewModelOf(::ScanningViewModel)
    singleOf(::ScanningUiExceptionHandler)
}