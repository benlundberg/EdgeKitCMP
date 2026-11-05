package com.app.edgekitcmp.core.analytics

interface AnalyticsTracker {
    fun trackEvent(eventName: String, params: Map<String, Any> = emptyMap())
    fun trackException(throwable: Throwable, params: Map<String, Any> = emptyMap())
    fun trackScreenView(screenName: String)
    fun trackBreadcrumb(name: String, params: Map<String, Any> = emptyMap())
}