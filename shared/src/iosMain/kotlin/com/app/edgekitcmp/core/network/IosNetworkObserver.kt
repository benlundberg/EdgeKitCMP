package com.app.edgekitcmp.core.network

import com.app.edgekitcmp.core.network.observer.NetworkObserver
import com.app.edgekitcmp.core.network.observer.model.NetworkStatus
import com.app.edgekitcmp.core.network.observer.model.NetworkType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import platform.Network.nw_interface_type_cellular
import platform.Network.nw_interface_type_wifi
import platform.Network.nw_interface_type_wired
import platform.Network.nw_path_get_status
import platform.Network.nw_path_monitor_cancel
import platform.Network.nw_path_monitor_create
import platform.Network.nw_path_monitor_set_queue
import platform.Network.nw_path_monitor_set_update_handler
import platform.Network.nw_path_monitor_start
import platform.Network.nw_path_status_satisfied
import platform.Network.nw_path_t
import platform.Network.nw_path_uses_interface_type
import platform.darwin.dispatch_queue_create

class IosNetworkObserver : NetworkObserver {

    private val monitor = nw_path_monitor_create()
    private val queue = dispatch_queue_create("com.app.edgekitcmp.network", null)

    private val _status = MutableStateFlow(NetworkStatus(false, NetworkType.NONE))
    override val status: StateFlow<NetworkStatus> = _status.asStateFlow()

    init {
        nw_path_monitor_set_update_handler(monitor) { path ->
            _status.value = path.toStatus()
        }
        nw_path_monitor_set_queue(monitor, queue)
        nw_path_monitor_start(monitor) // fires the handler immediately with the current path
    }

    override fun getCurrentStatus(): NetworkStatus = _status.value

    fun stop() = nw_path_monitor_cancel(monitor)

    private fun nw_path_t.toStatus(): NetworkStatus {
        if (nw_path_get_status(this) != nw_path_status_satisfied) {
            return NetworkStatus(false, NetworkType.NONE)
        }
        val type = when {
            nw_path_uses_interface_type(this, nw_interface_type_wifi) -> NetworkType.WIFI
            nw_path_uses_interface_type(this, nw_interface_type_cellular) -> NetworkType.MOBILE
            nw_path_uses_interface_type(this, nw_interface_type_wired) -> NetworkType.WIFI
            else -> NetworkType.WIFI // VPN / "other", same as your Android mapping
        }
        return NetworkStatus(true, type)
    }
}