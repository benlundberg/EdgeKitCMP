package com.app.edgekitcmp.core.di

import com.app.edgekitcmp.ble.di.bleCoreModules
import com.app.edgekitcmp.core.analytics.di.analyticsModule
import com.app.edgekitcmp.core.database.databaseModule
import com.app.edgekitcmp.core.network.di.networkModule
import com.app.edgekitcmp.core.network.di.observerModule
import com.app.edgekitcmp.core.notification.di.notificationModule
import com.app.edgekitcmp.core.permission.di.permissionModule
import com.app.edgekitcmp.features.app.di.appModule
import com.app.edgekitcmp.features.showcase.di.showcaseModule

val coreModules = listOf(
    appModule,
    networkModule,
    databaseModule,
    analyticsModule,
    permissionModule,
    notificationModule,
    observerModule,
) +
        /* Ble Core (api) module */
        bleCoreModules + 
        /* Showcase modules*/
        showcaseModule