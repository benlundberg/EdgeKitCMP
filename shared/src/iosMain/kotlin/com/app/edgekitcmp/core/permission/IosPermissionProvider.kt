package com.app.edgekitcmp.core.permission

import com.app.edgekitcmp.core.permission.model.Permission
import com.app.edgekitcmp.core.permission.model.PermissionState
import kotlinx.coroutines.suspendCancellableCoroutine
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

                Permission.Bluetooth -> TODO()
                Permission.Location -> TODO()
            }
        }
}