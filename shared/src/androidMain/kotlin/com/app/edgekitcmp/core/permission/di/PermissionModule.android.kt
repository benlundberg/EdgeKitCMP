package com.app.edgekitcmp.core.permission.di

import com.app.edgekitcmp.core.permission.AndroidPermissionProvider
import com.app.edgekitcmp.core.permission.PermissionProvider
import org.koin.android.ext.koin.androidApplication
import org.koin.dsl.bind
import org.koin.dsl.module

actual val permissionModule = module {
    single { AndroidPermissionProvider(androidApplication()) } bind PermissionProvider::class
}