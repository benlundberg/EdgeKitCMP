package com.app.edgekitcmp.core.notification

import android.app.Notification
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationChannelCompat
import androidx.core.app.NotificationManagerCompat
import com.app.edgekitcmp.core.notification.model.PushNotificationItem
import com.app.edgekitcmp.core.notification.model.PushNotificationType
import java.util.concurrent.atomic.AtomicInteger

class AndroidNotificationProvider(
    context: Context
) : NotificationProvider {

    private val appContext = context.applicationContext
    private val manager = NotificationManagerCompat.from(appContext)
    private val nextId = AtomicInteger(1)

    init { createChannels() }

    override fun send(model: PushNotificationItem): Boolean {
        if (!manager.areNotificationsEnabled()) return false

        val tag = model.id
        val notificationId = if (tag != null) 0 else nextId.getAndIncrement()   // same tag replaces the previous one

        val tapIntent = appContext.packageManager.getLaunchIntentForPackage(appContext.packageName)
            ?.apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                model.data.forEach { (key, value) -> putExtra(key, value) }   // read them in MainActivity to route
            }
        val pending = tapIntent?.let {
            PendingIntent.getActivity(
                appContext,
                tag?.hashCode() ?: notificationId,        // distinct request code, so extras are not shared between notifications
                it,
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
            )
        }

        val notification = Notification.Builder(appContext, model.type.channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(model.title)
            .setContentText(model.text)
            .setStyle(Notification.BigTextStyle().bigText(model.text))
            .setContentIntent(pending)
            .setAutoCancel(true)
            .build()

        manager.notify(tag, notificationId, notification)
        return true
    }

    override fun cancel(id: String) {
        manager.cancel(id, 0)
    }

    private fun createChannels() {
        PushNotificationType.entries.forEach { type ->
            manager.createNotificationChannel(
                NotificationChannelCompat.Builder(type.channelId, NotificationManagerCompat.IMPORTANCE_DEFAULT)
                    .setName(type.channelNameRes)   // user-visible in system settings: localize it
                    .build()
            )
        }
    }
}

private val PushNotificationType.channelId get() = "channel_${name.lowercase()}"

private val PushNotificationType.channelNameRes get() = name