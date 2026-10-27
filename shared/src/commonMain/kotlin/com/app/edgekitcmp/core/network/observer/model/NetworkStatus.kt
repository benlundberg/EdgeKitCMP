package com.app.edgekitcmp.core.network.observer.model

enum class NetworkType { WIFI, MOBILE, NONE }

data class NetworkStatus(
    val isConnected: Boolean,
    val type: NetworkType
)