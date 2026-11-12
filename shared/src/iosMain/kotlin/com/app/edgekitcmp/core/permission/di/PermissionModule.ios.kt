package com.app.edgekitcmp.core.permission.di

import com.app.edgekitcmp.core.permission.IosPermissionProvider
import com.app.edgekitcmp.core.permission.PermissionProvider
import org.koin.dsl.bind
import org.koin.dsl.module

actual val permissionModule = module {
    single { IosPermissionProvider() } bind PermissionProvider::class
}