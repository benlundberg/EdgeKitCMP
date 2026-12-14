package com.app.edgekitcmp.core.permission

import android.Manifest
import android.app.Application
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.app.edgekitcmp.core.permission.model.Permission
import com.app.edgekitcmp.core.permission.model.PermissionState
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

class AndroidPermissionProvider(
    private val app: Application
) : PermissionProvider {

    private var activity: ComponentActivity? = null
    private var launcher: ActivityResultLauncher<Array<String>>? = null
    private var pending: Pair<List<String>, CancellableContinuation<PermissionState>>? = null

    fun bind(activity: ComponentActivity) {
        this.activity = activity
        this.launcher = activity.registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { result ->
            handleResult(result)
        }
    }

    fun handleResult(result: Map<String, @JvmSuppressWildcards Boolean>) {
        val key = pending?.first ?: return
        val continuation = pending?.second ?: return

        pending = null

        val isGranted = key.all { result[it] == true }
        continuation.resume(if (isGranted) PermissionState.Granted else PermissionState.Denied)
    }

    fun unbind() {
        activity = null
        launcher = null
    }

    private fun isGranted(names: List<String>) = names.map { name ->
        ContextCompat.checkSelfPermission(app, name) == PackageManager.PERMISSION_GRANTED
    }

    override suspend fun requestPermission(permission: Permission): PermissionState =
        suspendCancellableCoroutine { continuation ->
            val names = when (permission) {
                Permission.Notifications -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) listOf(
                    Manifest.permission.POST_NOTIFICATIONS
                ) else null

                Permission.Bluetooth -> listOf(
                    Manifest.permission.BLUETOOTH_SCAN,
                    Manifest.permission.BLUETOOTH_CONNECT
                )

                Permission.Location -> listOf(
                    Manifest.permission.ACCESS_FINE_LOCATION
                )
            }

            when {
                names.isNullOrEmpty() -> continuation.resume(PermissionState.Granted)

                isGranted(names).all { it } -> continuation.resume(PermissionState.Granted)

                else -> {
                    activity?.let { act ->
                        if (!names.map { name -> act.shouldShowRequestPermissionRationale(name) }
                                .all { it }) {
                            launcher?.launch(names.toTypedArray())
                        }
                    } ?: continuation.resume(PermissionState.Denied)
                }
            }
        }

    override fun checkAvailability(permission: Permission): Boolean {
        return when (permission) {
            Permission.Notifications -> true
            Permission.Bluetooth -> true

            Permission.Location -> {
                val locationManager =
                    app.getSystemService(Context.LOCATION_SERVICE) as? android.location.LocationManager
                        ?: return false

                androidx.core.location.LocationManagerCompat.isLocationEnabled(locationManager)
            }
        }
    }

    override fun openSettings(permission: Permission) {
        when (permission) {
            Permission.Notifications -> Unit
            Permission.Bluetooth -> activity?.startActivity(Intent(Settings.ACTION_BLUETOOTH_SETTINGS))
            Permission.Location -> activity?.startActivity(Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS))
        }
    }
}