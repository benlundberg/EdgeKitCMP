package com.app.edgekitcmp.core.analytics

import android.util.Log

class AndroidDebugTracker : AnalyticsTracker {
    private val logTag = "DebugAnalytics"

    override fun trackEvent(
        eventName: String,
        params: Map<String, Any>,
    ) {
        Log.d(logTag, "📨 Event: $eventName\nParams: ${formatParams(params)}")
    }

    override fun trackException(
        throwable: Throwable,
        params: Map<String, Any>,
    ) {
        Log.e(logTag, "❗ Exception: ${throwable.message}\nParams: ${formatParams(params)}", throwable)
    }

    override fun trackScreenView(screenName: String) {
        Log.d(logTag, "🖥️ Screen View: $screenName")
    }

    override fun trackBreadcrumb(name: String, params: Map<String, Any>) {
        Log.d(logTag, "📸 Breadcrumb: $name\nParams: ${formatParams(params)}")
    }

    private fun formatParams(params: Map<String, Any>): String {
        return if (params.isEmpty()) "{}"
        else params.entries.joinToString(
            prefix = "{ ",
            postfix = " }",
            separator = ", "
        ) { "${it.key} = ${it.value}" }
    }
}