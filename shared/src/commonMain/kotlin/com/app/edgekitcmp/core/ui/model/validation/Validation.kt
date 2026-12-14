package com.app.edgekitcmp.core.ui.model.validation

import com.app.edgekitcmp.core.ui.model.text.UiText

interface Validation {
    val message: UiText
    fun isValid(value: String): Boolean

    data class Email(override val message: UiText) : Validation {
        override fun isValid(value: String): Boolean = Regex("""[^@\s]+@[^@\s]+\.[^@\s]+""").matches(value.trim())
    }

    data class Phone(override val message: UiText) : Validation {
        override fun isValid(value: String) =
            Regex("""\d{6,15}""").matches(value.filterNot { it in " -" })
    }

    data class MinLength(val min: Int, override val message: UiText) : Validation {
        override fun isValid(value: String) = value.length >= min
    }

    data class Pattern(val pattern: String, override val message: UiText) : Validation {
        override fun isValid(value: String) = Regex(pattern).matches(value)
    }
}