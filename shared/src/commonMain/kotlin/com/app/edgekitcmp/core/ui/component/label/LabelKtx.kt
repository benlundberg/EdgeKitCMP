package com.app.edgekitcmp.core.ui.component.label

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextGranularity.Companion.Character
import com.app.edgekitcmp.core.ui.model.text.UiText
import org.jetbrains.compose.resources.stringResource

@Composable
fun UiText.asString(): String = when (this) {
    is UiText.Plain -> value
    is UiText.Resource -> stringResource(res, *args)
    else -> ""
}

fun String.asFlagEmoji(): String {
    if (this.length != 2) return "🌐"
    val upper = this.uppercase()

    // Regional indicator symbols start at 0x1F1E6 for 'A'
    val codePoint1 = upper[0].code - 'A'.code + 0x1F1E6
    val codePoint2 = upper[1].code - 'A'.code + 0x1F1E6

    return codePointToString(codePoint1) + codePointToString(codePoint2)
}

private fun codePointToString(codePoint: Int): String {
    return if (codePoint in 0x10000..0x10FFFF) {
        val adjusted = codePoint - 0x10000
        val high = 0xD800 + (adjusted shr 10)
        val low = 0xDC00 + (adjusted and 0x3FF)
        "${high.toChar()}${low.toChar()}"
    } else {
        codePoint.toChar().toString()
    }
}