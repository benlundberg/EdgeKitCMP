package com.app.edgekitcmp.core.ui.model.input

import androidx.compose.runtime.Immutable
import com.app.edgekitcmp.core.ui.model.input.base.UiInputField
import com.app.edgekitcmp.core.ui.model.text.UiText

@Immutable
data class UiPhonePrefixModel(
    val countryCode: String?,
    val phonePrefix: String?
)

@Immutable
data class UiPhoneFieldModel(
    val prefixModel: UiPhonePrefixModel,
    override val value: String = "",
    override val label: UiText? = null,
    override val placeholder: UiText? = null,
    override val error: UiText? = null,
    override val hasError: Boolean = false,
    override val isMandatory: Boolean = false,
    override val enabled: Boolean = true,
    override val isReadyOnly: Boolean = false,
    override val singleLine: Boolean = true,
) : UiInputField {
    companion object {
        val selectablePrefixes: List<UiPhonePrefixModel> = listOf(
            UiPhonePrefixModel("AR", "+54"),
            UiPhonePrefixModel("AU", "+61"),
            UiPhonePrefixModel("AT", "+43"),
            UiPhonePrefixModel("BD", "+880"),
            UiPhonePrefixModel("BE", "+32"),
            UiPhonePrefixModel("BR", "+55"),
            UiPhonePrefixModel("CA", "+1"),
            UiPhonePrefixModel("CL", "+56"),
            UiPhonePrefixModel("CN", "+86"),
            UiPhonePrefixModel("CO", "+57"),
            UiPhonePrefixModel("CZ", "+420"),
            UiPhonePrefixModel("DK", "+45"),
            UiPhonePrefixModel("EG", "+20"),
            UiPhonePrefixModel("FI", "+358"),
            UiPhonePrefixModel("FR", "+33"),
            UiPhonePrefixModel("DE", "+49"),
            UiPhonePrefixModel("GR", "+30"),
            UiPhonePrefixModel("HU", "+36"),
            UiPhonePrefixModel("IN", "+91"),
            UiPhonePrefixModel("ID", "+62"),
            UiPhonePrefixModel("IE", "+353"),
            UiPhonePrefixModel("IL", "+972"),
            UiPhonePrefixModel("IT", "+39"),
            UiPhonePrefixModel("JP", "+81"),
            UiPhonePrefixModel("KR", "+82"),
            UiPhonePrefixModel("MX", "+52"),
            UiPhonePrefixModel("NL", "+31"),
            UiPhonePrefixModel("NZ", "+64"),
            UiPhonePrefixModel("NG", "+234"),
            UiPhonePrefixModel("NO", "+47"),
            UiPhonePrefixModel("PK", "+92"),
            UiPhonePrefixModel("PH", "+63"),
            UiPhonePrefixModel("PL", "+48"),
            UiPhonePrefixModel("PT", "+351"),
            UiPhonePrefixModel("RO", "+40"),
            UiPhonePrefixModel("RU", "+7"),
            UiPhonePrefixModel("SA", "+966"),
            UiPhonePrefixModel("SG", "+65"),
            UiPhonePrefixModel("ZA", "+27"),
            UiPhonePrefixModel("ES", "+34"),
            UiPhonePrefixModel("SE", "+46"),
            UiPhonePrefixModel("CH", "+41"),
            UiPhonePrefixModel("TH", "+66"),
            UiPhonePrefixModel("TR", "+90"),
            UiPhonePrefixModel("UA", "+380"),
            UiPhonePrefixModel("AE", "+971"),
            UiPhonePrefixModel("GB", "+44"),
            UiPhonePrefixModel("US", "+1"),
            UiPhonePrefixModel("VN", "+84")
        ).sortedBy { it.phonePrefix }
    }
}