package com.app.edgekitcmp.core.network.di

import com.app.edgekitcmp.core.network.observer.IosNetworkObserver
import com.app.edgekitcmp.core.network.observer.NetworkObserver
import org.koin.dsl.module

actual val observerModule = module {
    single<NetworkObserver> {
        IosNetworkObserver()
    }
}