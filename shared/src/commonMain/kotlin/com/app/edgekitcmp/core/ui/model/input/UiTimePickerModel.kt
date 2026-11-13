package com.app.edgekitcmp.core.ui.model.input

import androidx.compose.runtime.Immutable
import com.app.edgekitcmp.core.ui.model.input.base.UiInputField
import com.app.edgekitcmp.core.ui.model.text.UiText
import kotlinx.datetime.TimeZone
import kotlinx.datetime.number
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant

@Immutable
data class UiTimePickerModel(
    val selectedHour: Int?,
    val selectedMinute: Int?,
    override val label: UiText? = null,
    override val placeholder: UiText? = null,
    override val error: UiText? = null,
    override val hasError: Boolean = false,
    override val isMandatory: Boolean = false,
    override val enabled: Boolean = true,
    override val isReadyOnly: Boolean = false,
    override val singleLine: Boolean = true
) : UiInputField {

    override fun withValue(value: Any?): UiInputField {
        val pair = (value as? Pair<*, *>) ?: return this
        return copy(
            selectedHour = pair.first as? Int,
            selectedMinute = pair.second as? Int,
            hasError = false,
            error = null
        )
    }

    override val value: String get() = if (selectedHour != null && selectedMinute != null) "${selectedHour.toString().padStart(2, '0')}:${selectedMinute.toString().padStart(2, '0')}" else ""
}