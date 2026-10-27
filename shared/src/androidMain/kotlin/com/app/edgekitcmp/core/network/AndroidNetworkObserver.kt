package com.app.edgekitcmp.core.network

import android.annotation.SuppressLint
import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkCapabilities.TRANSPORT_CELLULAR
import android.net.NetworkCapabilities.TRANSPORT_ETHERNET
import android.net.NetworkCapabilities.TRANSPORT_WIFI
import android.net.NetworkRequest
import com.app.edgekitcmp.core.network.observer.NetworkObserver
import com.app.edgekitcmp.core.network.observer.model.NetworkStatus
import com.app.edgekitcmp.core.network.observer.model.NetworkType
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.buffer
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.stateIn

class AndroidNetworkObserver(
    context: Context,
    externalScope: CoroutineScope
) : NetworkObserver {

    private val connectivityManager =
        context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

    // Source of truth: only ever updated from callback data, never re-queried from the OS.
    private val activeNetworks = mutableMapOf<Network, NetworkCapabilities>()

    @SuppressLint("MissingPermission")
    override val status: StateFlow<NetworkStatus> = callbackFlow {
        val callback = object : ConnectivityManager.NetworkCallback() {
            override fun onLost(network: Network) {
                activeNetworks.remove(network)
                trySend(computeStatus())
            }

            override fun onCapabilitiesChanged(network: Network, cap: NetworkCapabilities) {
                activeNetworks[network] = cap
                trySend(computeStatus())
            }

            override fun onAvailable(network: Network) {
                // Don't send here — capabilities aren't guaranteed yet;
                // onCapabilitiesChanged will follow immediately with real data.
            }
        }

        val request = NetworkRequest.Builder()
            .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
            .addCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
            .build()

        connectivityManager.registerNetworkCallback(request, callback)
        trySend(computeStatus())

        awaitClose {
            connectivityManager.unregisterNetworkCallback(callback)
        }
    }
        .buffer(Channel.CONFLATED)
        .stateIn(
            scope = externalScope,
            started = SharingStarted.Eagerly,
            initialValue = computeStatus()
        )

    override fun getCurrentStatus(): NetworkStatus = computeStatus()

    private fun computeStatus(): NetworkStatus {
        val best = activeNetworks.values.firstOrNull { caps ->
            caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
                    caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_SUSPENDED) &&
                    caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
        } ?: return NetworkStatus(false, NetworkType.NONE)

        return NetworkStatus(isConnected = true, type = typeOf(best))
    }

    private fun typeOf(caps: NetworkCapabilities): NetworkType = when {
        caps.hasTransport(TRANSPORT_WIFI) -> NetworkType.WIFI
        caps.hasTransport(TRANSPORT_CELLULAR) -> NetworkType.MOBILE
        caps.hasTransport(TRANSPORT_ETHERNET) -> NetworkType.WIFI
        caps.hasTransport(NetworkCapabilities.TRANSPORT_BLUETOOTH) -> NetworkType.MOBILE
        caps.hasTransport(NetworkCapabilities.TRANSPORT_VPN) -> NetworkType.WIFI
        else -> NetworkType.NONE
    }
}