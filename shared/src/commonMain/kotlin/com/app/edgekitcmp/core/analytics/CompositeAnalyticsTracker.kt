package com.app.edgekitcmp.core.analytics

class CompositeAnalyticsTracker(
    private val trackers: List<AnalyticsTracker>
) : AnalyticsTracker {

    override fun trackEvent(
        eventName: String,
        params: Map<String, Any>
    ) {
        trackers.forEach { tracker ->
            tracker.trackEvent(eventName, params)
        }
    }

    override fun trackException(
        throwable: Throwable,
        params: Map<String, Any>
    ) {
        trackers.forEach { tracker ->
            tracker.trackException(throwable, params)
        }
    }

    override fun trackScreenView(screenName: String) {
        trackers.forEach { tracker ->
            tracker.trackScreenView(screenName)
        }
    }

    override fun trackBreadcrumb(
        name: String,
        params: Map<String, Any>
    ) {
        trackers.forEach { tracker ->
            tracker.trackBreadcrumb(name, params)
        }
    }
}