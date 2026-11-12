package com.app.edgekitcmp.core.ui.component.network

import androidx.lifecycle.ViewModel
import com.app.edgekitcmp.core.network.observer.NetworkObserver

class OfflineModeViewModel(private val networkObserver: NetworkObserver) : ViewModel() {
    val state get() = networkObserver.status
}