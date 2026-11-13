package com.app.edgekitcmp.core.ui.component.input

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerDialog
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.regular.Clock
import com.app.edgekitcmp.core.ui.component.input.base.BaseInputField
import com.app.edgekitcmp.core.ui.component.input.base.BaseInputWrapper
import com.app.edgekitcmp.core.ui.model.input.UiTimePickerModel
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.core.ui.preview.BasePreview
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock

@Composable
fun CustomTimePicker(
    model: UiTimePickerModel,
    onTimeSelected: (Pair<Int, Int>) -> Unit,
    modifier: Modifier = Modifier
) {
    var showDialog by remember { mutableStateOf(false) }

    BaseInputWrapper(
        label = model.label,
        hasError = model.hasError,
        error = model.error,
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(modifier = modifier) {
            BaseInputField(
                model = model,
                onValueChange = { },
                modifier = modifier,
                leadingIcon = {
                    Icon(
                        imageVector = RegularGroup.Clock,
                        contentDescription = null
                    )
                }
            )

            if (model.enabled) {
                Box(
                    modifier
                        .matchParentSize()
                        .clickable { showDialog = true }
                )
            }
        }
    }

    if (showDialog) {
        CustomTimePickerDialog(
            initialHour = model.selectedHour,
            initialMinute = model.selectedMinute,
            onTimeSelected = onTimeSelected,
            onDismiss = {
                showDialog = false
            }
        )
    }
}

@Composable
private fun CustomTimePickerDialog(
    initialHour: Int?,
    initialMinute: Int?,
    onTimeSelected: (Pair<Int, Int>) -> Unit,
    onDismiss: () -> Unit
) {
    val now = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault())

    val timePickerState = rememberTimePickerState(
        initialHour = initialHour ?: now.hour,
        initialMinute = initialMinute ?: now.minute,
        is24Hour = true
    )

    TimePickerDialog(
        title = { Text("Select Time") },
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(
                onClick = {
                    onTimeSelected(Pair(timePickerState.hour, timePickerState.minute))
                    onDismiss()
                }
            ) {
                Text("OK")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    ) {
        TimePicker(state = timePickerState)
    }
}


@Composable
@Preview(showBackground = true)
private fun CustomTimePickerLightPreview() {
    BasePreview {
        CustomTimePicker(
            model = UiTimePickerModel(
                selectedHour = null,
                selectedMinute = null,
                label = UiText.Plain("Time"),
            ),
            onTimeSelected = {

            },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun CustomTimePickerDarkPreview() {
    BasePreview(darkTheme = true) {
        CustomTimePicker(
            model = UiTimePickerModel(
                selectedHour = null,
                selectedMinute = null,
                label = UiText.Plain("Time"),
            ),
            onTimeSelected = {

            },
            modifier = Modifier.fillMaxWidth()
        )
    }
}
