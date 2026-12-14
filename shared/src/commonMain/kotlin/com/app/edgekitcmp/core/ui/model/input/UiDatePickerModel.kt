package com.app.edgekitcmp.core.ui.model.input

import androidx.compose.runtime.Immutable
import com.app.edgekitcmp.core.ui.model.input.base.UiInputField
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.core.ui.model.validation.Validation
import kotlinx.datetime.TimeZone
import kotlinx.datetime.number
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant

@Immutable
data class UiDatePickerModel(
    val selectedDate: Long?,
    val maxDate: Long? = null,
    val minDate: Long? = null,
    override val id: String? = null,
    override val label: UiText? = null,
    override val placeholder: UiText? = null,
    override val error: UiText? = null,
    override val isMandatory: Boolean = false,
    override val enabled: Boolean = true,
    override val isReadOnly: Boolean = true,
    override val singleLine: Boolean = true,
    override val validations: List<Validation> = emptyList()
) : UiInputField {

    override val value: String get() = formatLongToDateText(selectedDate)

    private fun formatLongToDateText(millis: Long?): String {
        if (millis == null) return ""

        // Convert UTC milliseconds to an Instant
        val instant = Instant.fromEpochMilliseconds(millis)

        // Convert to local time zone date
        val localDateTime = instant.toLocalDateTime(TimeZone.currentSystemDefault())
        val date = localDateTime.date

        // Format into a readable string (e.g., "2026-11-02")
        return "${date.year}-${date.month.number.toString().padStart(2, '0')}-${
            date.day.toString().padStart(2, '0')
        }"
    }

    override fun withValue(value: Any) = copy(
        selectedDate = (value as? Long),
        error = null
    )

    override fun withError(error: UiText?) = copy(error = error)
}