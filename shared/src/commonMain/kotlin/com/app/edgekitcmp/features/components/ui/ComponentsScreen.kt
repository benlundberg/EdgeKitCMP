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
import com.app.edgekitcmp.core.ui.component.input.CustomDropdown
import com.app.edgekitcmp.core.ui.component.input.CustomFilterDropdown
import com.app.edgekitcmp.core.ui.component.input.CustomTextField
import com.app.edgekitcmp.core.ui.component.scaffold.CustomScaffold
import com.app.edgekitcmp.core.ui.model.UiDropdownItemModel
import com.app.edgekitcmp.core.ui.theme.AppTheme
import com.app.edgekitcmp.features.components.ui.model.ComponentsUiState
import org.koin.compose.viewmodel.koinViewModel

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
            onTextChanged = viewModel::onTextFieldChanged,
            onPasswordChanged = viewModel::onPasswordChanged,
            onSearchTextChanged = viewModel::onSearchTextFieldChanged,
            onDropdownSelected = viewModel::onDropdownSelected,
            onFilterDropdownSelected = viewModel::onFilterDropdownSelected
        )
    }
}

@Composable
private fun ComponentsContent(
    state: ComponentsUiState,
    onTextChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onSearchTextChanged: (String) -> Unit,
    onDropdownSelected: (UiDropdownItemModel) -> Unit,
    onFilterDropdownSelected: (UiDropdownItemModel?) -> Unit
) {
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(AppTheme.spacings.defaultPagePadding)
            .verticalScroll(rememberScrollState())
            .imePadding()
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
    }
}