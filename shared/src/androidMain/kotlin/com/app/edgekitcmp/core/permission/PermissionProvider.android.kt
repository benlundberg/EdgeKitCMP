package com.app.edgekitcmp.core.permission

import org.koin.android.ext.koin.androidApplication
import org.koin.dsl.bind
import org.koin.dsl.module

actual val permissionModule = module {
    single { AndroidPermissionProvider(androidApplication()) } bind  PermissionProvider::class
}