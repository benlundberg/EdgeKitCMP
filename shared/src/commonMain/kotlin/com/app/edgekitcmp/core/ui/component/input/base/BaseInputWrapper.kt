package com.app.edgekitcmp.core.ui.component.input.base

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.app.edgekitcmp.core.ui.component.label.asString
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.core.ui.theme.AppTheme

@Composable
fun BaseInputWrapper(
    label: UiText?,
    hasError: Boolean,
    error: UiText?,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.s)
    ) {
        label?.let {
            Text(
                text = it.asString(),
                style = MaterialTheme.typography.labelMedium
            )
        }

        content()

        AnimatedVisibility(visible = hasError && !error?.asString().isNullOrEmpty()) {
            Text(
                text = error?.asString() ?: "",
                color = AppTheme.color.red,
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}