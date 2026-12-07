package com.app.edgekitcmp.core.network.di

import com.app.edgekitcmp.core.config.AppConfig
import com.app.edgekitcmp.core.network.client.createHttpClient
import com.app.edgekitcmp.core.network.demo.demoEngine
import com.app.edgekitcmp.core.network.factory.httpClientEngine
import com.app.edgekitcmp.core.ui.component.network.OfflineModeViewModel
import io.ktor.client.engine.HttpClientEngine
import kotlinx.serialization.json.Json
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val networkModule = module {
    single { Json { ignoreUnknownKeys = true; explicitNulls = false } }
    single<HttpClientEngine> {
        if (AppConfig.useDemoBackend) demoEngine(get()) else httpClientEngine()
    }
    single {
        createHttpClient(
            engine = get(),
            json = get(),
            baseUrl = "",
            isDebug = AppConfig.isDebug,
            analyticsTracker = get()
        )
    }
    viewModelOf(::OfflineModeViewModel)
}

expect val observerModule: Module