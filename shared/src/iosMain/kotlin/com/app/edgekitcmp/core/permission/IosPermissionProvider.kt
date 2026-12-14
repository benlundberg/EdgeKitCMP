package com.app.edgekitcmp.core.permission

import com.app.edgekitcmp.core.permission.model.Permission
import com.app.edgekitcmp.core.permission.model.PermissionState
import kotlinx.coroutines.suspendCancellableCoroutine
import platform.CoreBluetooth.CBCentralManager
import platform.CoreBluetooth.CBManagerAuthorizationAllowedAlways
import platform.CoreBluetooth.CBManagerAuthorizationDenied
import platform.CoreBluetooth.CBManagerAuthorizationRestricted
import platform.UserNotifications.UNAuthorizationOptionAlert
import platform.UserNotifications.UNAuthorizationOptionBadge
import platform.UserNotifications.UNAuthorizationOptionSound
import platform.UserNotifications.UNUserNotificationCenter
import kotlin.coroutines.resume

class IosPermissionProvider : PermissionProvider {
    override suspend fun requestPermission(permission: Permission): PermissionState =
        suspendCancellableCoroutine { continuation ->
            when (permission) {
                Permission.Notifications -> {
                    val center = UNUserNotificationCenter.currentNotificationCenter()
                    center.requestAuthorizationWithOptions(
                        UNAuthorizationOptionAlert or UNAuthorizationOptionSound or UNAuthorizationOptionBadge
                    ) { granted, _ ->
                        continuation.resume(if (granted) PermissionState.Granted else PermissionState.Denied)
                    }
                }

                Permission.Bluetooth -> {
                    val status = CBCentralManager.authorization
                    val state = when(status) {
                        CBManagerAuthorizationAllowedAlways -> PermissionState.Granted
                        CBManagerAuthorizationRestricted,
                        CBManagerAuthorizationDenied -> PermissionState.Denied
                        else -> PermissionState.NotDetermined
                    }
                    continuation.resume(state)
                }
                Permission.Location -> continuation.resume(PermissionState.Granted)
            }
        }

    override fun checkAvailability(permission: Permission): Boolean {
        return when (permission) {
            Permission.Notifications -> true
            Permission.Bluetooth -> true
            Permission.Location -> true
        }
    }

    override fun openSettings(permission: Permission) {
    }
}