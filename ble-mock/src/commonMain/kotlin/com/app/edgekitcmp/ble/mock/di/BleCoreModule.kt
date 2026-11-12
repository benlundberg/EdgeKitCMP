package com.app.edgekitcmp.ble.di

import com.app.edgekitcmp.ble.api.di.bleApiModule
import com.app.edgekitcmp.ble.api.domain.BleCommandRepository
import com.app.edgekitcmp.ble.api.domain.BleConnectionRepository
import com.app.edgekitcmp.ble.api.domain.BleConnectionStateRepository
import com.app.edgekitcmp.ble.api.domain.BleScanRepository
import com.app.edgekitcmp.ble.mock.domain.FakeBleRepositoryImpl
import org.koin.core.module.Module
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

private val bleModule = module {
    singleOf(::FakeBleRepositoryImpl) {
        bind<BleConnectionRepository>()
        bind<BleCommandRepository>()
        bind<BleScanRepository>()
        bind<BleConnectionStateRepository>()
        bind<BleNotificationRepository>()
    }
}

public val bleCoreModules: List<Module> = listOf(bleModule, bleApiModule)
