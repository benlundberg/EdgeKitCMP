package com.app.edgekitcmp.core.ui.component.loading

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.app.edgekitcmp.core.ui.preview.BasePreview

@Composable
fun CustomLoading() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
@Preview(showBackground = true)
private fun CustomLoadingLightPreview() {
    BasePreview {
        CustomLoading()
    }
}

@Composable
@Preview(showBackground = true)
private fun CustomLoadingDarkPreview() {
    BasePreview(darkTheme = true) {
        CustomLoading()
    }
}