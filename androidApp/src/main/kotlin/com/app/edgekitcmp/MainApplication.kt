package com.app.edgekitcmp

import android.app.Application
import com.app.edgekitcmp.core.config.AppConfig
import com.app.edgekitcmp.core.di.coreModules
import com.app.edgekitcmp.core.permission.permissionModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MainApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        AppConfig.isDebug = BuildConfig.DEBUG

        startKoin {
            androidContext(this@MainApplication)
            modules(coreModules + permissionModule)
        }
    }
}