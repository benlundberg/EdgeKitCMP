package com.app.edgekitcmp.core.ui.component.backhandler

import androidx.compose.runtime.Composable

@Composable
expect fun PlatformBackHandler(enabled: Boolean, onBack: () -> Unit)