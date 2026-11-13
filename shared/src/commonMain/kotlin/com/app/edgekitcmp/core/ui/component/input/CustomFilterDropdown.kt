package com.app.edgekitcmp.core.ui.component.input

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.app.edgekitcmp.core.ui.component.input.base.BaseInputField
import com.app.edgekitcmp.core.ui.component.input.base.BaseInputWrapper
import com.app.edgekitcmp.core.ui.component.label.asString
import com.app.edgekitcmp.core.ui.model.input.UiDropdownItemModel
import com.app.edgekitcmp.core.ui.model.input.UiDropdownModel
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomFilterDropdown(
    model: UiDropdownModel,
    onItemSelected: (UiDropdownItemModel?) -> Unit,
    modifier: Modifier = Modifier
) {
    val focusManager = LocalFocusManager.current
    var isExpanded by remember { mutableStateOf(false) }
    var text by remember { mutableStateOf(model.value) }

    // Pre-resolve strings once (asString() may be @Composable, so call it in composition)
    val itemsWithTitles = model.items.map { it to it.text.asString() }

    val filtered = remember(text, model.items) {
        itemsWithTitles.filter { (_, title) -> title.startsWith(text, ignoreCase = true) }
    }

    ExposedDropdownMenuBox(
        expanded = isExpanded,
        onExpandedChange = { requested ->
            // Ignore tap/focus requests to open; the menu is opened by typing only
            if (!requested) isExpanded = false
        },
        modifier = modifier
    ) {
        BaseInputWrapper(
            label = model.label,
            hasError = model.hasError,
            error = model.error,
            modifier = Modifier.fillMaxWidth()
        ) {
            BaseInputField(
                model = model.copy(value = text),
                onValueChange = { newText ->
                    text = newText

                    val exact = itemsWithTitles.firstOrNull { (_, title) ->
                        title.equals(newText, ignoreCase = true)
                    }

                    exact?.second?.let { exactTitle -> text = exactTitle }

                    if (model.selectedItem?.id != exact?.first?.id) {
                        onItemSelected(exact?.first)
                    }

                    isExpanded = newText.isNotEmpty() &&
                            exact == null &&
                            itemsWithTitles.any { (_, title) ->
                                title.startsWith(newText, ignoreCase = true)
                            }
                },
                modifier = modifier
                    .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryEditable, true)
                    .fillMaxWidth()
            )
        }

        if (filtered.isNotEmpty()) {
            ExposedDropdownMenu(
                expanded = isExpanded,
                onDismissRequest = { isExpanded = false },
                modifier = Modifier.heightIn(max = 240.dp)
            ) {
                filtered.forEach { (item, title) ->
                    DropdownMenuItem(
                        text = { Text(title, style = MaterialTheme.typography.bodyLarge) },
                        onClick = {
                            text = title
                            onItemSelected(item)
                            isExpanded = false
                            focusManager.clearFocus()
                        },
                        contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                    )
                }
            }
        }
    }
}

@Composable
private fun CustomFilterDropdownPreviewContent() {
    val items = listOf(
        UiDropdownItemModel(id = "1", text = UiText.Plain("Apple")),
        UiDropdownItemModel(id = "2", text = UiText.Plain("Banana")),
        UiDropdownItemModel(id = "3", text = UiText.Plain("Cherry"))
    )

    Column(
        modifier = Modifier.padding(AppTheme.spacings.m),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        CustomFilterDropdown(
            model = UiDropdownModel(
                label = UiText.Plain("Filter Fruit"),
                items = items,
                placeholder = UiText.Plain("Type to filter...")
            ),
            onItemSelected = {},
            modifier = Modifier.fillMaxWidth()
        )

        CustomFilterDropdown(
            model = UiDropdownModel(
                label = UiText.Plain("Filter Fruit (Error)"),
                items = items,
                error = UiText.Plain("Invalid selection"),
                hasError = true
            ),
            onItemSelected = {},
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun CustomFilterDropdownLightPreview() {
    BasePreview {
        CustomFilterDropdownPreviewContent()
    }
}

@Composable
@Preview(showBackground = true)
private fun CustomFilterDropdownDarkPreview() {
    BasePreview(darkTheme = true) {
        CustomFilterDropdownPreviewContent()
    }
}