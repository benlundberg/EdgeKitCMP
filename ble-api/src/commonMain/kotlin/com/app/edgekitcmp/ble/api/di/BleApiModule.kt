package com.app.edgekitcmp.ble.api.di

import com.app.edgekitcmp.ble.api.data.source.BleConnectionStateDataSource
import com.app.edgekitcmp.ble.api.data.source.BleConnectionStateDataSourceImpl
import com.app.edgekitcmp.ble.api.data.source.BleScanStateDataSource
import com.app.edgekitcmp.ble.api.data.source.BleScanStateDataSourceImpl
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val bleApiModule = module {
    singleOf(::BleConnectionStateDataSourceImpl) bind BleConnectionStateDataSource::class
    singleOf(::BleScanStateDataSourceImpl) bind BleScanStateDataSource::class
}