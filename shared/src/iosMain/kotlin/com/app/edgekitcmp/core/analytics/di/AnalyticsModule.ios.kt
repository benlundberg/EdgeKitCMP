package com.app.edgekitcmp.core.analytics.di

import com.app.edgekitcmp.core.analytics.AnalyticsTracker
import com.app.edgekitcmp.core.analytics.IosDebugTracker
import com.app.edgekitcmp.core.config.AppConfig

actual fun trackers(): List<AnalyticsTracker> {
    val trackers = mutableListOf<AnalyticsTracker>()

    if (AppConfig.isDebug) {
        trackers.add(IosDebugTracker())
    }

    return trackers
}