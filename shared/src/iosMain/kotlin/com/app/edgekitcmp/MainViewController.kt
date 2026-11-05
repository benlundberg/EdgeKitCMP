package com.app.edgekitcmp

import androidx.compose.ui.window.ComposeUIViewController
import com.app.edgekitcmp.core.di.coreModules
import com.app.edgekitcmp.core.permission.permissionModule
import com.app.edgekitcmp.features.app.ui.App
import org.koin.core.context.startKoin
import org.koin.mp.KoinPlatform
import platform.UIKit.UIViewController

private fun ensureKoin() {
    if (KoinPlatform.getKoinOrNull() == null) {
        startKoin { modules(coreModules + permissionModule) }
    }
}

fun MainViewController(): UIViewController {
    ensureKoin()
    return ComposeUIViewController { App() }
}