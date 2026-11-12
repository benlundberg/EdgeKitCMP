package com.app.edgekitcmp.core.notification.di

import com.app.edgekitcmp.core.notification.AndroidNotificationProvider
import com.app.edgekitcmp.core.notification.NotificationProvider
import org.koin.dsl.bind
import org.koin.dsl.module

actual val notificationModule = module {
    single { AndroidNotificationProvider(get()) } bind NotificationProvider::class
}