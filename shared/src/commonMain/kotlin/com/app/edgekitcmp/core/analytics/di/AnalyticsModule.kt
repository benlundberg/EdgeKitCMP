package com.app.edgekitcmp.core.analytics.di

import com.app.edgekitcmp.core.analytics.AnalyticsTracker
import com.app.edgekitcmp.core.analytics.CompositeAnalyticsTracker
import org.koin.dsl.module

val analyticsModule = module {
    single<AnalyticsTracker> { CompositeAnalyticsTracker(trackers()) }
}

expect fun trackers(): List<AnalyticsTracker>