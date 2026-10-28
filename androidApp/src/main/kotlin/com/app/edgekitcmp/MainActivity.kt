package com.app.edgekitcmp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.app.edgekitcmp.core.permission.AndroidPermissionProvider
import com.app.edgekitcmp.features.app.ui.App
import org.koin.mp.KoinPlatform

class MainActivity : ComponentActivity() {
    private val permission: AndroidPermissionProvider by lazy {
        KoinPlatform.getKoin().get<AndroidPermissionProvider>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        permission.bind(this)
        setContent { App() }
    }

    override fun onDestroy() {
        super.onDestroy()
        permission.unbind()
    }
}