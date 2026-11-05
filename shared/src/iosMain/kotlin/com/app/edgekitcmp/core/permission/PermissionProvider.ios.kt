package com.app.edgekitcmp.core.permission

import org.koin.dsl.bind
import org.koin.dsl.module

actual val permissionModule = module {
    single { IosPermissionProvider() } bind  PermissionProvider::class
}