package com.app.edgekitcmp.core.ui.component.backhandler

import androidx.compose.runtime.Composable

@Composable
actual fun PlatformBackHandler(enabled: Boolean, onBack: () -> Unit) {
    // no system back button, nothing to intercept
}