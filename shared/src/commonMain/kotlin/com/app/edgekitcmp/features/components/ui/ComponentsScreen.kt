package com.app.edgekitcmp.features.components.ui

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.unit.dp
import com.app.edgekitcmp.core.ui.component.input.CustomDatePicker
import com.app.edgekitcmp.core.ui.component.input.CustomDropdown
import com.app.edgekitcmp.core.ui.component.input.CustomFilterDropdown
import com.app.edgekitcmp.core.ui.component.input.CustomPhoneField
import com.app.edgekitcmp.core.ui.component.input.CustomTextField
import com.app.edgekitcmp.core.ui.component.input.CustomTimePicker
import com.app.edgekitcmp.core.ui.component.scaffold.CustomScaffold
import com.app.edgekitcmp.core.ui.model.input.UiDropdownItemModel
import com.app.edgekitcmp.core.ui.model.input.UiPhonePrefixModel
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme
import com.app.edgekitcmp.features.components.ui.model.ComponentsUiState
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ComponentsScreen(
    viewModel: ComponentsViewModel = koinViewModel(),
    onBack: () -> Unit
) {
    val scrollState = rememberScrollState()
    val state by viewModel.stateFlow.collectAsState()

    CustomScaffold(
        title = "Components",
        onBack = onBack
    ) {
        ComponentsContent(
            state = state,
            scrollState = scrollState,
            onTextChanged = viewModel::onTextFieldChanged,
            onPasswordChanged = viewModel::onPasswordChanged,
            onSearchTextChanged = viewModel::onSearchTextFieldChanged,
            onDropdownSelected = viewModel::onDropdownSelected,
            onFilterDropdownSelected = viewModel::onFilterDropdownSelected,
            onDateSelected = viewModel::onDateSelected,
            onEditChanged = viewModel::onEditFieldChanged,
            onPhoneNumberChanged = viewModel::onPhoneNumberChanged,
            onPrefixChanged = viewModel::onPrefixChanged,
            onTimeSelected = viewModel::onTimeSelected
        )
    }
}

@Composable
private fun ComponentsContent(
    state: ComponentsUiState,
    scrollState: ScrollState,
    onTextChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onSearchTextChanged: (String) -> Unit,
    onDropdownSelected: (UiDropdownItemModel) -> Unit,
    onFilterDropdownSelected: (UiDropdownItemModel?) -> Unit,
    onDateSelected: (Long?) -> Unit,
    onEditChanged: (String) -> Unit,
    onPhoneNumberChanged: (String) -> Unit,
    onPrefixChanged: (UiPhonePrefixModel) -> Unit,
    onTimeSelected: (Int, Int) -> Unit
) {
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(AppTheme.spacings.defaultPagePadding)
            .imePadding()
            .verticalScroll(scrollState)
            .pointerInput(Unit) {
                detectTapGestures(onTap = { focusManager.clearFocus() })
            },
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        CustomTextField(
            model = state.textField,
            onValueChange = onTextChanged,
            modifier = Modifier.fillMaxWidth()
        )

        CustomTextField(
            model = state.passwordField,
            onValueChange = onPasswordChanged,
            modifier = Modifier.fillMaxWidth()
        )

        CustomTextField(
            model = state.searchField,
            onValueChange = onSearchTextChanged,
            modifier = Modifier.fillMaxWidth()
        )

        CustomPhoneField(
            model = state.phoneField,
            onPrefixChanged = onPrefixChanged,
            onPhoneNumberChanged = onPhoneNumberChanged,
        )

        CustomDropdown(
            model = state.dropDrown,
            onItemSelected = onDropdownSelected,
            modifier = Modifier.fillMaxWidth()
        )

        CustomFilterDropdown(
            model = state.filterDropDrown,
            onItemSelected = onFilterDropdownSelected,
            modifier = Modifier.fillMaxWidth()
        )

        CustomDatePicker(
            model = state.datePicker,
            onDateSelected = onDateSelected,
            modifier = Modifier.fillMaxWidth()
        )

        CustomTimePicker(
            model = state.timeField,
            onTimeSelected = onTimeSelected,
            modifier = Modifier.fillMaxWidth()
        )

        CustomTextField(
            model = state.editField,
            onValueChange = onEditChanged,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )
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
        scrollState = rememberScrollState(),
        onTextChanged = {},
        onPasswordChanged = {},
        onSearchTextChanged = {},
        onDropdownSelected = {},
        onFilterDropdownSelected = {},
        onDateSelected = {},
        onEditChanged = {},
        onPrefixChanged = {},
        onPhoneNumberChanged = {},
        onTimeSelected = { _, _ -> }
    )
}