package com.app.edgekitcmp.core.permission

import com.app.edgekitcmp.core.permission.model.Permission
import com.app.edgekitcmp.core.permission.model.PermissionState

interface PermissionProvider {
    suspend fun requestPermission(permission: Permission): PermissionState
    fun checkAvailability(permission: Permission): Boolean
    fun openSettings(permission: Permission)
}