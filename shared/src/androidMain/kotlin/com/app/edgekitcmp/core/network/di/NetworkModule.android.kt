package com.app.edgekitcmp.core.network.di

import com.app.edgekitcmp.core.network.observer.AndroidNetworkObserver
import com.app.edgekitcmp.core.network.observer.NetworkObserver
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

actual val observerModule = module {
    single<NetworkObserver> {
        AndroidNetworkObserver(
            context = androidContext(),
            externalScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
        )
    }
}