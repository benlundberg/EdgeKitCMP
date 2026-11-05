package com.app.edgekitcmp.core.ui.component.input

import androidx.compose.foundation.layout.fillMaxWidth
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
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.regular.CaretDown
import com.app.edgekitcmp.core.ui.component.input.base.BaseInputField
import com.app.edgekitcmp.core.ui.component.input.base.BaseInputWrapper
import com.app.edgekitcmp.core.ui.component.label.asString
import com.app.edgekitcmp.core.ui.model.input.UiDropdownItemModel
import com.app.edgekitcmp.core.ui.model.input.UiDropdownModel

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