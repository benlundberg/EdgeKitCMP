package com.app.edgekitcmp.core.network.factory

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import java.util.concurrent.TimeUnit

actual fun httpClientEngine(): HttpClientEngine = OkHttp.create {
    config {
        connectTimeout(15, TimeUnit.SECONDS)
    }
}