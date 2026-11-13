package com.app.edgekitcmp.core.ui.component.input

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.regular.CaretDown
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
fun CustomDropdown(
    model: UiDropdownModel,
    onItemSelected: (UiDropdownItemModel) -> Unit,
    modifier: Modifier = Modifier,
    isFullWidth: Boolean = true
) {
    var isExpanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = isExpanded,
        onExpandedChange = { isExpanded = !isExpanded },
        modifier = modifier
    ) {
        val selectedText = model.selectedItem?.text?.asString() ?: ""

        BaseInputWrapper(
            label = model.label,
            hasError = model.hasError,
            error = model.error,
        ) {
            BaseInputField(
                model = model.copy(value = selectedText),
                onValueChange = { },
                trailingIcon = {
                    Icon(
                        imageVector = RegularGroup.CaretDown,
                        contentDescription = null
                    )
                },
                modifier = Modifier
                    .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable, true)
                    .then(if (isFullWidth) Modifier.fillMaxWidth() else Modifier)
            )
        }

        ExposedDropdownMenu(
            expanded = isExpanded,
            onDismissRequest = { isExpanded = false }
        ) {
            model.items.forEach {
                DropdownMenuItem(
                    text = { Text(it.text.asString(), style = MaterialTheme.typography.bodyLarge) },
                    onClick = {
                        onItemSelected(it)
                        isExpanded = false
                    },
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                )
            }
        }
    }
}

@Composable
private fun CustomDropdownPreviewContent() {
    val items = listOf(
        UiDropdownItemModel(id = "1", text = UiText.Plain("Option 1")),
        UiDropdownItemModel(id = "2", text = UiText.Plain("Option 2")),
        UiDropdownItemModel(id = "3", text = UiText.Plain("Option 3"))
    )

    Column(
        modifier = Modifier.padding(AppTheme.spacings.m),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        CustomDropdown(
            model = UiDropdownModel(
                label = UiText.Plain("Select Option"),
                items = items,
                selectedItem = items.first()
            ),
            onItemSelected = {},
            modifier = Modifier.fillMaxWidth()
        )

        CustomDropdown(
            model = UiDropdownModel(
                label = UiText.Plain("Select Option (Error)"),
                items = items,
                error = UiText.Plain("Please select an option"),
                hasError = true
            ),
            onItemSelected = {},
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun CustomDropdownLightPreview() {
    BasePreview {
        CustomDropdownPreviewContent()
    }
}

@Composable
@Preview(showBackground = true)
private fun CustomDropdownDarkPreview() {
    BasePreview(darkTheme = true) {
        CustomDropdownPreviewContent()
    }
}