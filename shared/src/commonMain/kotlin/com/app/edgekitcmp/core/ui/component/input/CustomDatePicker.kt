package com.app.edgekitcmp.core.ui.component.input

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.regular.CalendarBlank
import com.app.edgekitcmp.core.ui.component.input.base.BaseInputField
import com.app.edgekitcmp.core.ui.component.input.base.BaseInputWrapper
import com.app.edgekitcmp.core.ui.model.input.UiDatePickerModel
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant

@Composable
fun CustomDatePicker(
    model: UiDatePickerModel,
    onDateSelected: (Long?) -> Unit,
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
                        imageVector = RegularGroup.CalendarBlank,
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
        CustomDatePickerDialog(
            initialSelectedDateMillis = model.selectedDate,
            onDateSelected = onDateSelected,
            onDismiss = {
                showDialog = false
            },
            maxDate = model.maxDate,
            minDate = model.minDate
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CustomDatePickerDialog(
    initialSelectedDateMillis: Long?,
    onDateSelected: (Long?) -> Unit,
    onDismiss: () -> Unit,
    maxDate: Long?,
    minDate: Long?
) {
    val minLocalDate = minDate?.let {
        Instant.fromEpochMilliseconds(it).toLocalDateTime(TimeZone.currentSystemDefault()).date
    }
    val maxLocalDate = maxDate?.let {
        Instant.fromEpochMilliseconds(it).toLocalDateTime(TimeZone.currentSystemDefault()).date
    }

    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis,
        selectableDates = object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                val targetDate = Instant.fromEpochMilliseconds(utcTimeMillis)
                    .toLocalDateTime(TimeZone.currentSystemDefault()).date

                val afterMin = minLocalDate?.let { targetDate >= it } ?: true
                val beforeMax = maxLocalDate?.let { targetDate <= it } ?: true

                return afterMin && beforeMax
            }
        }
    )

    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(
                onClick = {
                    onDateSelected(datePickerState.selectedDateMillis)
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
        DatePicker(state = datePickerState)
    }
}


@Composable
private fun CustomDatePickerPreviewContent() {
    Box(
        modifier = Modifier.padding(AppTheme.spacings.m)
    ) {
        CustomDatePicker(
            model = UiDatePickerModel(
                selectedDate = null,
                label = UiText.Plain("Date"),
            ),
            onDateSelected = {},
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun CustomDatePickerLightPreview() {
    BasePreview {
        CustomDatePickerPreviewContent()
    }
}

@Composable
@Preview(showBackground = true)
private fun CustomDatePickerDarkPreview() {
    BasePreview(darkTheme = true) {
        CustomDatePickerPreviewContent()
    }
}
