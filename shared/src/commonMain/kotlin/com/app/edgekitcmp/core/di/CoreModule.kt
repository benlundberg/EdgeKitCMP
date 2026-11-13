package com.app.edgekitcmp.core.di

import com.app.edgekitcmp.ble.di.bleCoreModules
import com.app.edgekitcmp.core.analytics.di.analyticsModule
import com.app.edgekitcmp.core.database.databaseModule
import com.app.edgekitcmp.core.network.di.networkModule
import com.app.edgekitcmp.core.network.di.observerModule
import com.app.edgekitcmp.core.notification.di.notificationModule
import com.app.edgekitcmp.core.permission.di.permissionModule
import com.app.edgekitcmp.features.app.di.appModule
import com.app.edgekitcmp.features.ble.di.bleModule
import com.app.edgekitcmp.features.components.di.componentsModule
import com.app.edgekitcmp.features.ecommerce.di.ecommerceModule
import com.app.edgekitcmp.features.home.di.homeModule
import com.app.edgekitcmp.features.notes.di.notesModule
import com.app.edgekitcmp.features.settings.di.settingsModule
import com.app.edgekitcmp.features.snackbar.di.snackBarModule

val coreModules = listOf(
    appModule,
    homeModule,
    settingsModule,
    snackBarModule,
    networkModule,
    databaseModule,
    ecommerceModule,
    componentsModule,
    analyticsModule,
    bleModule,
    permissionModule,
    notificationModule,
    observerModule,
    notesModule
) + bleCoreModules

