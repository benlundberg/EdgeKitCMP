package com.app.edgekitcmp.core.permission

import com.app.edgekitcmp.core.permission.model.Permission
import com.app.edgekitcmp.core.permission.model.PermissionState
import org.koin.core.module.Module

interface PermissionProvider {
    suspend fun requestPermission(permission: Permission): PermissionState
}

expect val permissionModule: Module