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
data class UiTimePickerModel(
    val selectedHour: Int?,
    val selectedMinute: Int?,
    override val id: String? = null,
    override val label: UiText? = null,
    override val placeholder: UiText? = null,
    override val error: UiText? = null,
    override val isMandatory: Boolean = false,
    override val enabled: Boolean = true,
    override val isReadOnly: Boolean = false,
    override val singleLine: Boolean = true,
    override val validations: List<Validation> = emptyList(),
) : UiInputField {

    override fun withValue(value: Any): UiInputField {
        val pair = (value as? Pair<*, *>) ?: return this

        return copy(
            selectedHour = pair.first as? Int,
            selectedMinute = pair.second as? Int,
            error = null
        )
    }

    override fun withError(error: UiText?) = copy(error = error)

    override val value: String get() = if (selectedHour != null && selectedMinute != null) "${selectedHour.toString().padStart(2, '0')}:${selectedMinute.toString().padStart(2, '0')}" else ""
}