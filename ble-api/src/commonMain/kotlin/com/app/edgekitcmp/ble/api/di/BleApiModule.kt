package com.app.edgekitcmp.ble.api.di

import com.app.edgekitcmp.ble.api.data.source.BleConnectionStateDataSource
import com.app.edgekitcmp.ble.api.data.source.BleConnectionStateDataSourceImpl
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val bleApiModule = module {
    singleOf(::BleConnectionStateDataSourceImpl) bind BleConnectionStateDataSource::class
}