package com.app.edgekitcmp.core.notification

import com.app.edgekitcmp.core.notification.model.PushNotificationItem
import platform.Foundation.NSLog
import platform.Foundation.NSUUID
import platform.UserNotifications.UNAuthorizationStatusAuthorized
import platform.UserNotifications.UNAuthorizationStatusProvisional
import platform.UserNotifications.UNMutableNotificationContent
import platform.UserNotifications.UNNotification
import platform.UserNotifications.UNNotificationPresentationOptionBanner
import platform.UserNotifications.UNNotificationPresentationOptionSound
import platform.UserNotifications.UNNotificationPresentationOptions
import platform.UserNotifications.UNNotificationRequest
import platform.UserNotifications.UNNotificationSound
import platform.UserNotifications.UNUserNotificationCenter
import platform.UserNotifications.UNUserNotificationCenterDelegateProtocol
import platform.darwin.NSObject
import kotlin.concurrent.Volatile

internal class IosNotificationProvider : NotificationProvider {

    private val center = UNUserNotificationCenter.currentNotificationCenter()
    private val delegate = ForegroundPresenter()          // the delegate is weak, so keep a reference
    @Volatile private var authorized = false

    init {
        center.delegate = delegate
        refreshAuthorization()
    }

    override fun send(model: PushNotificationItem): Boolean {
        refreshAuthorization()
        if (!authorized) return false

        val content = UNMutableNotificationContent().apply {
            setTitle(model.title)
            setBody(model.text)
            setSound(UNNotificationSound.defaultSound)
            setUserInfo(model.data.mapKeys { it.key as Any? })      // for routing when the user taps it
        }
        // the same identifier replaces the previous notification
        val request = UNNotificationRequest.requestWithIdentifier(model.id ?: NSUUID().UUIDString, content, null)
        center.addNotificationRequest(request) { error ->
            if (error != null) NSLog("Notification failed: ${error.localizedDescription}")
        }
        return true
    }

    override fun cancel(id: String) {
        center.removePendingNotificationRequestsWithIdentifiers(listOf(id))
        center.removeDeliveredNotificationsWithIdentifiers(listOf(id))
    }

    fun refreshAuthorization() {
        center.getNotificationSettingsWithCompletionHandler { settings ->
            authorized = settings?.authorizationStatus.let {
                it == UNAuthorizationStatusAuthorized || it == UNAuthorizationStatusProvisional
            }
        }
    }
}

private class ForegroundPresenter : NSObject(), UNUserNotificationCenterDelegateProtocol {
    // without this iOS shows nothing while the app is in the foreground
    override fun userNotificationCenter(
        center: UNUserNotificationCenter,
        willPresentNotification: UNNotification,
        withCompletionHandler: (UNNotificationPresentationOptions) -> Unit,
    ) {
        withCompletionHandler(UNNotificationPresentationOptionBanner or UNNotificationPresentationOptionSound)
    }
}