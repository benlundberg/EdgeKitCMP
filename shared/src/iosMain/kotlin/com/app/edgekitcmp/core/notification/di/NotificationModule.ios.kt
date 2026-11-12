package com.app.edgekitcmp.core.notification.di

import com.app.edgekitcmp.core.notification.IosNotificationProvider
import com.app.edgekitcmp.core.notification.NotificationProvider
import org.koin.dsl.bind
import org.koin.dsl.module

actual val notificationModule = module {
    single { IosNotificationProvider() } bind NotificationProvider::class
}