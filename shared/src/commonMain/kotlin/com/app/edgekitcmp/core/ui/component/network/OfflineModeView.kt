package com.app.edgekitcmp.core.ui.component.network

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.regular.WifiSlash
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme
import com.app.edgekitcmp.core.ui.theme.bold
import com.app.edgekitcmp.resources.Res
import com.app.edgekitcmp.resources.network_off_text
import com.app.edgekitcmp.resources.network_off_title
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun OfflineModeView(
    viewModel: OfflineModeViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()

    AnimatedVisibility(!state.isConnected) {
        OfflineModeContent()
    }
}

@Composable
fun OfflineModeContent() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.s),
        modifier = Modifier.padding(top = AppTheme.spacings.s)
    ) {
        Icon(
            imageVector = RegularGroup.WifiSlash,
            contentDescription = null,
            tint = AppTheme.color.red
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.xs)
        ) {
            Text(
                text = stringResource(
                    Res.string.network_off_title,
                ).uppercase(),
                style = MaterialTheme.typography.bodyMedium.bold,
                color = AppTheme.color.red
            )
            Text(
                text = stringResource(
                    Res.string.network_off_text,
                ),
                style = MaterialTheme.typography.bodySmall,
                color = AppTheme.color.red
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    BasePreview {
        OfflineModeContent()
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    BasePreview(darkTheme = true) {
        OfflineModeContent()
    }
}

