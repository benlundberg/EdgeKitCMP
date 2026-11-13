package com.app.edgekitcmp.features.components.ui

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.tooling.preview.Preview
import com.app.edgekitcmp.core.ui.component.input.CustomDatePicker
import com.app.edgekitcmp.core.ui.component.input.CustomDropdown
import com.app.edgekitcmp.core.ui.component.input.CustomFilterDropdown
import com.app.edgekitcmp.core.ui.component.input.CustomPhoneField
import com.app.edgekitcmp.core.ui.component.input.CustomTextField
import com.app.edgekitcmp.core.ui.component.input.CustomTimePicker
import com.app.edgekitcmp.core.ui.component.scaffold.CustomScaffold
import com.app.edgekitcmp.core.ui.model.input.UiDatePickerModel
import com.app.edgekitcmp.core.ui.model.input.UiDropdownModel
import com.app.edgekitcmp.core.ui.model.input.UiPhoneFieldModel
import com.app.edgekitcmp.core.ui.model.input.UiTextFieldModel
import com.app.edgekitcmp.core.ui.model.input.UiTimePickerModel
import com.app.edgekitcmp.core.ui.model.input.base.UiInputField
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme
import com.app.edgekitcmp.features.components.ui.model.ComponentsUiState
import org.koin.compose.viewmodel.koinViewModel

internal class DemoSection(val title: UiText, val content: @Composable () -> Unit)

@Composable
fun ComponentsScreen(
    viewModel: ComponentsViewModel = koinViewModel(),
    onBack: () -> Unit
) {
    val state by viewModel.stateFlow.collectAsState()

    CustomScaffold(
        title = "Components",
        onBack = onBack
    ) {
        ComponentsContent(
            state = state,
            onValueChanged = viewModel::onFieldChange
        )
    }
}

@Composable
private fun ComponentsContent(
    state: ComponentsUiState,
    onValueChanged: (UiInputField, Any?) -> Unit
) {
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(AppTheme.spacings.defaultPagePadding)
            .imePadding()
            .verticalScroll(rememberScrollState())
            .pointerInput(Unit) {
                detectTapGestures(onTap = { focusManager.clearFocus() })
            },
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.xl)
    ) {
        state.fields.forEach { field ->
            when (field) {
                is UiTextFieldModel -> {
                    CustomTextField(
                        model = field,
                        onValueChange = { onValueChanged(field, it) },
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                is UiPhoneFieldModel -> {
                    CustomPhoneField(
                        model = field,
                        onPrefixChanged = { onValueChanged(field, it) },
                        onPhoneNumberChanged = { onValueChanged(field, it) },
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                is UiDropdownModel -> {
                    if (field.isReadyOnly) {
                        CustomDropdown(
                            model = field,
                            onItemSelected = { onValueChanged(field, it) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    } else {
                        CustomFilterDropdown(
                            model = field,
                            onItemSelected = { onValueChanged(field, it) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                is UiDatePickerModel -> {
                    CustomDatePicker(
                        model = field,
                        onDateSelected = { onValueChanged(field, it) },
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                is UiTimePickerModel -> {
                    CustomTimePicker(
                        model = field,
                        onTimeSelected = { onValueChanged(field, it) },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun ComponentsLightPreview() {
    BasePreview {
        ComponentsPreviewContent()
    }
}

@Composable
@Preview(showBackground = true)
private fun ComponentsDarkPreview() {
    BasePreview(darkTheme = true) {
        ComponentsPreviewContent()
    }
}

@Composable
private fun ComponentsPreviewContent() {
    ComponentsContent(
        state = ComponentsUiState(),
        onValueChanged = { _, _ -> }
    )
}