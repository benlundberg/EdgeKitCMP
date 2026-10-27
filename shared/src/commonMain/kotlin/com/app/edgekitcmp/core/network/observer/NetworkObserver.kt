package com.app.edgekitcmp.core.network.observer

import com.app.edgekitcmp.core.network.observer.model.NetworkStatus
import kotlinx.coroutines.flow.StateFlow

interface NetworkObserver {
    val status: StateFlow<NetworkStatus>
    fun getCurrentStatus(): NetworkStatus
}