package com.app.edgekitcmp.core.analytics

class IosDebugTracker : AnalyticsTracker {
    private val logTag = "DebugAnalytics"

    override fun trackEvent(eventName: String, params: Map<String, Any>) {
        println("[$logTag] 📨 Event: $eventName\nParams: ${formatParams(params)}")
    }

    override fun trackException(throwable: Throwable, params: Map<String, Any>) {
        println("[$logTag] ❗ Exception: ${throwable.message}\nParams: ${formatParams(params)}")
        println(throwable.stackTraceToString())
    }

    override fun trackScreenView(screenName: String) {
        println("[$logTag] 🖥️ Screen View: $screenName")
    }

    override fun trackBreadcrumb(name: String, params: Map<String, Any>) {
        println("[$logTag] 📸 Breadcrumb: $name\nParams: ${formatParams(params)}")
    }

    private fun formatParams(params: Map<String, Any>): String =
        if (params.isEmpty()) "{}"
        else params.entries.joinToString(prefix = "{ ", postfix = " }", separator = ", ") {
            "${it.key} = ${it.value}"
        }
}