package com.app.edgekitcmp.core.ui.component.input

import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.app.edgekitcmp.core.ui.component.input.base.BaseInputField
import com.app.edgekitcmp.core.ui.component.input.base.BaseInputWrapper
import com.app.edgekitcmp.core.ui.model.input.TextFieldType
import com.app.edgekitcmp.core.ui.model.input.UiPhoneFieldModel
import com.app.edgekitcmp.core.ui.model.input.UiPhonePrefixModel
import com.app.edgekitcmp.core.ui.model.input.UiTextFieldModel
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme

@Composable
fun CustomPhoneField(
    model: UiPhoneFieldModel,
    onPrefixChanged: (UiPhonePrefixModel) -> Unit,
    onPhoneNumberChanged: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var isModalVisible by remember { mutableStateOf(false) }

    BaseInputWrapper(
        label = model.label,
        hasError = model.hasError,
        error = model.error,
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.s)
        ) {
            Box(
                modifier = Modifier
                    .width(135.dp)
            ) {
                BaseInputField(
                    model = model.prefixModel,
                    onValueChange = {}
                )

                Box(
                    modifier
                        .matchParentSize()
                        .clickable { isModalVisible = true }
                )
            }

            BaseInputField(
                model = model,
                onValueChange = {
                    onPhoneNumberChanged(it)
                },
                modifier = Modifier.weight(1f),
                keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Phone)
            )
        }
    }

    if (isModalVisible) {
        PrefixModalSheet(
            onDismiss = { isModalVisible = false },
            onPrefixSelected = { prefix ->
                isModalVisible = false
                onPrefixChanged(prefix)
            },
            items = UiPhoneFieldModel.countries,
            selectedPrefix = model.prefixModel
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PrefixModalSheet(
    onDismiss: () -> Unit,
    onPrefixSelected: (UiPhonePrefixModel) -> Unit,
    items: List<UiPhonePrefixModel>,
    selectedPrefix: UiPhonePrefixModel
) {
    val sheetState = rememberBottomSheetState(
        initialValue = SheetValue.Hidden,
        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded)
    )

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        modifier = Modifier.fillMaxHeight(),
        dragHandle = { BottomSheetDefaults.DragHandle() }
    ) {
        PrefixModalSheetContent(
            onPrefixSelected,
            items,
            selectedPrefix
        )
    }
}

@Composable
private fun PrefixModalSheetContent(
    onPrefixSelected: (UiPhonePrefixModel) -> Unit,
    items: List<UiPhonePrefixModel>,
    selectedPrefix: UiPhonePrefixModel
) {
    val focusManager = LocalFocusManager.current
    val listState = rememberLazyListState()

    var query by remember { mutableStateOf("") }

    val list = if (query.isEmpty()) items else items.filter {
        it.name.startsWith(
            query,
            ignoreCase = true
        )
    }

    val nestedScrollConnection = remember {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                if (source == NestedScrollSource.UserInput) {
                    focusManager.clearFocus()
                }
                return Offset.Zero
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
    ) {
        CustomTextField(
            model = UiTextFieldModel(
                value = query,
                type = TextFieldType.Search
            ),
            onValueChange = {
                query = it
            },
            modifier = Modifier.padding(AppTheme.spacings.m)
        )

        LazyColumn(
            modifier = Modifier
                .imePadding()
                .nestedScroll(nestedScrollConnection)
                .pointerInput(Unit) {
                    detectTapGestures(
                        onTap = { focusManager.clearFocus() },
                    )
                },
            state = listState,
            contentPadding = PaddingValues(AppTheme.spacings.m),
        ) {
            items(list) { item ->
                Text(
                    text = "${item.flagEmoji} ${item.name} ${item.prefix}",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier
                        .clickable { onPrefixSelected(item) }
                        .padding(vertical = AppTheme.spacings.m)
                )
                HorizontalDivider()
            }
        }
    }
}

@Composable
private fun PrefixModalSheetPreviewContent() {
    PrefixModalSheetContent(
        onPrefixSelected = {},
        items = UiPhoneFieldModel.countries,
        selectedPrefix = UiPhoneFieldModel.defaultPrefix
    )
}

@Composable
@Preview(showBackground = true)
private fun ModalLightPreview() {
    BasePreview {
        PrefixModalSheetPreviewContent()
    }
}

@Composable
@Preview(showBackground = true)
private fun ModalDarkPreview() {
    BasePreview(darkTheme = true) {
        PrefixModalSheetPreviewContent()
    }
}

@Composable
private fun PhoneFieldPreviewContent() {
    Box(modifier = Modifier.padding(AppTheme.spacings.m)) {
        CustomPhoneField(
            model = UiPhoneFieldModel(
                label = UiText.Plain("Phone number"),
                prefixModel = UiPhoneFieldModel.defaultPrefix
            ),
            onPhoneNumberChanged = {},
            onPrefixChanged = {},
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun PhoneLightPreview() {
    BasePreview {
        PhoneFieldPreviewContent()
    }
}

@Composable
@Preview(showBackground = true)
private fun PhoneDarkPreview() {
    BasePreview(darkTheme = true) {
        PhoneFieldPreviewContent()
    }
}