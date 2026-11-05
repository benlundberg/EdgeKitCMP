package com.app.edgekitcmp.core.network.client

import com.app.edgekitcmp.core.analytics.AnalyticsTracker
import com.app.edgekitcmp.core.analytics.model.EventName
import com.app.edgekitcmp.core.analytics.model.ParamName
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.observer.ResponseObserver
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import io.ktor.http.isSuccess
import kotlinx.serialization.json.Json
import io.ktor.serialization.kotlinx.json.json

fun createHttpClient(
    engine: HttpClientEngine,
    json: Json,
    baseUrl: String,
    isDebug: Boolean,
    analyticsTracker: AnalyticsTracker
): HttpClient = HttpClient(engine) {
    expectSuccess = true

    install(ContentNegotiation) { json(json) }

    install(HttpTimeout) {
        requestTimeoutMillis = 30_000
        connectTimeoutMillis = 15_000
    }

    install(DefaultRequest) {
        url(baseUrl)
        contentType(ContentType.Application.Json)
    }

    if (isDebug) {
        install(Logging) {
            level = LogLevel.HEADERS
            sanitizeHeader { it == HttpHeaders.Authorization }
        }
    }

    install(ResponseObserver) {
        onResponse { response ->
            val request = response.call.request
            val cleanPath = normalizePath(request.url.encodedPath)

            analyticsTracker.trackEvent(
                eventName = EventName.Network.API_CALL,
                params = mapOf(
                    ParamName.URL to cleanPath,
                    ParamName.STATUS_CODE to response.status.value,
                    ParamName.METHOD to response.call.request.method.value,
                    ParamName.SUCCESS to response.status.isSuccess()
                )
            )
        }
    }
}

private fun normalizePath(path: String): String {
    return path
        .split("/")
        .filterNot { it.isNotEmpty() && it.all { c -> c.isDigit() } }
        .joinToString("/")
}

