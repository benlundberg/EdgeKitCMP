package com.app.edgekitcmp.core.notification

import com.app.edgekitcmp.core.notification.model.PushNotificationItem

interface NotificationProvider {
    fun send(model: PushNotificationItem): Boolean
    fun cancel(id: String)
}