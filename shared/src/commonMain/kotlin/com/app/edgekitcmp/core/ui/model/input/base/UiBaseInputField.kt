package com.app.edgekitcmp.core.ui.model.input.base

import com.app.edgekitcmp.core.ui.model.text.UiText

interface UiInputField {
    val value: String
    val label: UiText?
    val placeholder: UiText?
    val error: UiText?
    val hasError: Boolean
    val isMandatory: Boolean
    val enabled: Boolean
    val isReadyOnly: Boolean
    val singleLine: Boolean

    fun withValue(value: Any?): UiInputField
}