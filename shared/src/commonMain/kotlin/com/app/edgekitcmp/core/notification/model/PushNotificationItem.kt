package com.app.edgekitcmp.core.notification.model

enum class PushNotificationType { GENERAL }

data class PushNotificationItem(
    val type: PushNotificationType,
    val title: String,
    val text: String,
    val id: String? = null,                                   // same id replaces the previous notification
    val data: Map<String, String> = emptyMap()
)