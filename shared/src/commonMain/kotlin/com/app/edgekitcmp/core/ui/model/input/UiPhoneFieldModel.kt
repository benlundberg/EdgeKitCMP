package com.app.edgekitcmp.core.ui.model.input

import androidx.compose.runtime.Immutable
import com.app.edgekitcmp.core.ui.model.input.base.UiInputField
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.core.ui.model.validation.Validation
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Immutable
@Serializable
data class UiPhonePrefixModel(
    val name: String,
    val code: String,
    val prefix: String,
    override val id: String? = null,
    override val label: UiText? = null,
    override val placeholder: UiText? = UiText.Plain("+XX"),
    override val error: UiText? = null,
    override val isMandatory: Boolean = false,
    override val enabled: Boolean = true,
    override val isReadOnly: Boolean = true,
    override val singleLine: Boolean = false,
    override val validations: List<Validation> = emptyList()
) : UiInputField {

    override fun withValue(value: Any) = copy(error = null)

    override fun withError(error: UiText?) = copy(error = error)

    val flagEmoji: String
        get() = if (code.length == 2) {
            code.uppercase().map { char ->
                val codePoint = 0x1F1E6 + (char - 'A')
                val high = ((codePoint - 0x10000) shr 10) + 0xD800
                val low = ((codePoint - 0x10000) and 0x3FF) + 0xDC00
                charArrayOf(high.toChar(), low.toChar()).concatToString()
            }.joinToString("")
        } else ""

    override val value: String
        get() = "$flagEmoji $prefix"

}

@Immutable
data class UiPhoneFieldModel(
    val prefixModel: UiPhonePrefixModel,
    override val id: String? = null,
    override val value: String = "",
    override val label: UiText? = null,
    override val placeholder: UiText? = null,
    override val error: UiText? = null,
    override val isMandatory: Boolean = false,
    override val enabled: Boolean = true,
    override val isReadOnly: Boolean = false,
    override val singleLine: Boolean = true,
    override val validations: List<Validation> = emptyList()
) : UiInputField {

    override fun withValue(value: Any): UiInputField {
        return (value as? UiPhonePrefixModel)?.let {
            copy(
                prefixModel = it,
                error = null,
            )
        } ?: copy(
            value = value.toString(),
            error = null,
        )
    }

    override fun withError(error: UiText?) = copy(error = error)

    companion object {
        // language=json
        private val countriesJson = """
            [
              { "name": "افغانستان", "code": "AF", "prefix": "+93" },
              { "name": "Åland", "code": "AX", "prefix": "+358" },
              { "name": "Shqipëria", "code": "AL", "prefix": "+355" },
              { "name": "الجزائر", "code": "DZ", "prefix": "+213" },
              { "name": "Amerika Sāmoa", "code": "AS", "prefix": "+1-684" },
              { "name": "Andorra", "code": "AD", "prefix": "+376" },
              { "name": "Angola", "code": "AO", "prefix": "+244" },
              { "name": "Anguilla", "code": "AI", "prefix": "+1-264" },
              { "name": "Antarctica", "code": "AQ", "prefix": "+672" },
              { "name": "Antigua and Barbuda", "code": "AG", "prefix": "+1-268" },
              { "name": "Argentina", "code": "AR", "prefix": "+54" },
              { "name": "Հայաստան", "code": "AM", "prefix": "+374" },
              { "name": "Aruba", "code": "AW", "prefix": "+297" },
              { "name": "Australia", "code": "AU", "prefix": "+61" },
              { "name": "Österreich", "code": "AT", "prefix": "+43" },
              { "name": "Azərbaycan", "code": "AZ", "prefix": "+994" },
              { "name": "The Bahamas", "code": "BS", "prefix": "+1-242" },
              { "name": "البحرين", "code": "BH", "prefix": "+973" },
              { "name": "বাংলাদেশ", "code": "BD", "prefix": "+880" },
              { "name": "Barbados", "code": "BB", "prefix": "+1-246" },
              { "name": "Беларусь", "code": "BY", "prefix": "+375" },
              { "name": "België / Belgique", "code": "BE", "prefix": "+32" },
              { "name": "Belize", "code": "BZ", "prefix": "+501" },
              { "name": "Bénin", "code": "BJ", "prefix": "+229" },
              { "name": "Bermuda", "code": "BM", "prefix": "+1-441" },
              { "name": "འབྲུག་ཡུལ", "code": "BT", "prefix": "+975" },
              { "name": "Bolivia", "code": "BO", "prefix": "+591" },
              { "name": "Bonaire, Sint Eustatius en Saba", "code": "BQ", "prefix": "+599" },
              { "name": "Bosna i Hercegovina", "code": "BA", "prefix": "+387" },
              { "name": "Botswana", "code": "BW", "prefix": "+267" },
              { "name": "Bouvetøya", "code": "BV", "prefix": "+47" },
              { "name": "Brasil", "code": "BR", "prefix": "+55" },
              { "name": "British Indian Ocean Territory", "code": "IO", "prefix": "+246" },
              { "name": "Negara Brunei Darussalam", "code": "BN", "prefix": "+673" },
              { "name": "България", "code": "BG", "prefix": "+359" },
              { "name": "Burkina Faso", "code": "BF", "prefix": "+226" },
              { "name": "Uburundi", "code": "BI", "prefix": "+257" },
              { "name": "Cabo Verde", "code": "CV", "prefix": "+238" },
              { "name": "កម្ពុជា", "code": "KH", "prefix": "+855" },
              { "name": "Cameroun", "code": "CM", "prefix": "+237" },
              { "name": "Canada", "code": "CA", "prefix": "+1" },
              { "name": "Cayman Islands", "code": "KY", "prefix": "+1-345" },
              { "name": "Ködörösêse tî Bêafrîka", "code": "CF", "prefix": "+236" },
              { "name": "Tchad", "code": "TD", "prefix": "+235" },
              { "name": "Chile", "code": "CL", "prefix": "+56" },
              { "name": "中国", "code": "CN", "prefix": "+86" },
              { "name": "Christmas Island", "code": "CX", "prefix": "+61" },
              { "name": "Cocos (Keeling) Islands", "code": "CC", "prefix": "+61" },
              { "name": "Colombia", "code": "CO", "prefix": "+57" },
              { "name": "Komori", "code": "KM", "prefix": "+269" },
              { "name": "République du Congo", "code": "CG", "prefix": "+242" },
              { "name": "République démocratique du Congo", "code": "CD", "prefix": "+243" },
              { "name": "Cook Islands", "code": "CK", "prefix": "+682" },
              { "name": "Costa Rica", "code": "CR", "prefix": "+506" },
              { "name": "Côte d'Ivoire", "code": "CI", "prefix": "+225" },
              { "name": "Hrvatska", "code": "HR", "prefix": "+385" },
              { "name": "Cuba", "code": "CU", "prefix": "+53" },
              { "name": "Curaçao", "code": "CW", "prefix": "+599" },
              { "name": "Κύπρος / Kıbrıs", "code": "CY", "prefix": "+357" },
              { "name": "Česko", "code": "CZ", "prefix": "+420" },
              { "name": "Danmark", "code": "DK", "prefix": "+45" },
              { "name": "Djibouti", "code": "DJ", "prefix": "+253" },
              { "name": "Dominica", "code": "DM", "prefix": "+1-767" },
              { "name": "República Dominicana", "code": "DO", "prefix": "+1-809" },
              { "name": "Ecuador", "code": "EC", "prefix": "+593" },
              { "name": "مصر", "code": "EG", "prefix": "+20" },
              { "name": "El Salvador", "code": "SV", "prefix": "+503" },
              { "name": "Guinea Ecuatorial", "code": "GQ", "prefix": "+240" },
              { "name": "ኤርትራ", "code": "ER", "prefix": "+291" },
              { "name": "Eesti", "code": "EE", "prefix": "+372" },
              { "name": "eSwatini", "code": "SZ", "prefix": "+268" },
              { "name": "ኢትዮጵያ", "code": "ET", "prefix": "+251" },
              { "name": "Falkland Islands", "code": "FK", "prefix": "+500" },
              { "name": "Føroyar", "code": "FO", "prefix": "+298" },
              { "name": "Viti", "code": "FJ", "prefix": "+679" },
              { "name": "Suomi", "code": "FI", "prefix": "+358" },
              { "name": "France", "code": "FR", "prefix": "+33" },
              { "name": "Guyane française", "code": "GF", "prefix": "+594" },
              { "name": "Polynésie française", "code": "PF", "prefix": "+689" },
              { "name": "Terres australes françaises", "code": "TF", "prefix": "+262" },
              { "name": "Gabon", "code": "GA", "prefix": "+241" },
              { "name": "The Gambia", "code": "GM", "prefix": "+220" },
              { "name": "საქართველო", "code": "GE", "prefix": "+995" },
              { "name": "Deutschland", "code": "DE", "prefix": "+49" },
              { "name": "Ghana", "code": "GH", "prefix": "+233" },
              { "name": "Gibraltar", "code": "GI", "prefix": "+350" },
              { "name": "Ελλάδα", "code": "GR", "prefix": "+30" },
              { "name": "Kalaallit Nunaat", "code": "GL", "prefix": "+299" },
              { "name": "Grenada", "code": "GD", "prefix": "+1-473" },
              { "name": "Guadeloupe", "code": "GP", "prefix": "+590" },
              { "name": "Guåhån", "code": "GU", "prefix": "+1-671" },
              { "name": "Guatemala", "code": "GT", "prefix": "+502" },
              { "name": "Guernsey", "code": "GG", "prefix": "+44-1481" },
              { "name": "Guinée", "code": "GN", "prefix": "+224" },
              { "name": "Guiné-Bissau", "code": "GW", "prefix": "+245" },
              { "name": "Guyana", "code": "GY", "prefix": "+592" },
              { "name": "Haïti / Ayiti", "code": "HT", "prefix": "+509" },
              { "name": "Heard Island and McDonald Islands", "code": "HM", "prefix": "+672" },
              { "name": "Sancta Sedes", "code": "VA", "prefix": "+379" },
              { "name": "Honduras", "code": "HN", "prefix": "+504" },
              { "name": "香港", "code": "HK", "prefix": "+852" },
              { "name": "Magyarország", "code": "HU", "prefix": "+36" },
              { "name": "Ísland", "code": "IS", "prefix": "+354" },
              { "name": "भारत", "code": "IN", "prefix": "+91" },
              { "name": "Indonesia", "code": "ID", "prefix": "+62" },
              { "name": "ایران", "code": "IR", "prefix": "+98" },
              { "name": "العراق", "code": "IQ", "prefix": "+964" },
              { "name": "Éire", "code": "IE", "prefix": "+353" },
              { "name": "Ellan Vannin", "code": "IM", "prefix": "+44-1624" },
              { "name": "ישראל", "code": "IL", "prefix": "+972" },
              { "name": "Italia", "code": "IT", "prefix": "+39" },
              { "name": "Jamaica", "code": "JM", "prefix": "+1-876" },
              { "name": "日本", "code": "JP", "prefix": "+81" },
              { "name": "Jersey", "code": "JE", "prefix": "+44-1534" },
              { "name": "الأردن", "code": "JO", "prefix": "+962" },
              { "name": "Қазақстан", "code": "KZ", "prefix": "+7" },
              { "name": "Kenya", "code": "KE", "prefix": "+254" },
              { "name": "Kiribati", "code": "KI", "prefix": "+686" },
              { "name": "조선민주주의인민공화국", "code": "KP", "prefix": "+850" },
              { "name": "대한민국", "code": "KR", "prefix": "+82" },
              { "name": "الكويت", "code": "KW", "prefix": "+965" },
              { "name": "Кыргызстан", "code": "KG", "prefix": "+996" },
              { "name": "ສປປ ລາວ", "code": "LA", "prefix": "+856" },
              { "name": "Latvija", "code": "LV", "prefix": "+371" },
              { "name": "لبنان", "code": "LB", "prefix": "+961" },
              { "name": "Lesotho", "code": "LS", "prefix": "+266" },
              { "name": "Liberia", "code": "LR", "prefix": "+231" },
              { "name": "ليبيا", "code": "LY", "prefix": "+218" },
              { "name": "Liechtenstein", "code": "LI", "prefix": "+423" },
              { "name": "Lietuva", "code": "LT", "prefix": "+370" },
              { "name": "Lëtzebuerg", "code": "LU", "prefix": "+352" },
              { "name": "澳門", "code": "MO", "prefix": "+853" },
              { "name": "Madagasikara", "code": "MG", "prefix": "+261" },
              { "name": "Malaŵi", "code": "MW", "prefix": "+265" },
              { "name": "Malaysia", "code": "MY", "prefix": "+60" },
              { "name": "ދިވެހިރާއްޖެ", "code": "MV", "prefix": "+960" },
              { "name": "Mali", "code": "ML", "prefix": "+223" },
              { "name": "Malta", "code": "MT", "prefix": "+356" },
              { "name": "M̧ajeļ", "code": "MH", "prefix": "+692" },
              { "name": "Martinique", "code": "MQ", "prefix": "+596" },
              { "name": "موريتانيا", "code": "MR", "prefix": "+222" },
              { "name": "Maurice", "code": "MU", "prefix": "+230" },
              { "name": "Mayotte", "code": "YT", "prefix": "+262" },
              { "name": "México", "code": "MX", "prefix": "+52" },
              { "name": "Micronesia", "code": "FM", "prefix": "+691" },
              { "name": "Moldova", "code": "MD", "prefix": "+373" },
              { "name": "Monaco", "code": "MC", "prefix": "+377" },
              { "name": "Монгол улс", "code": "MN", "prefix": "+976" },
              { "name": "Црна Гора / Crna Gora", "code": "ME", "prefix": "+382" },
              { "name": "Montserrat", "code": "MS", "prefix": "+1-664" },
              { "name": "المغرب", "code": "MA", "prefix": "+212" },
              { "name": "Moçambique", "code": "MZ", "prefix": "+258" },
              { "name": "မြန်မာ", "code": "MM", "prefix": "+95" },
              { "name": "Namibia", "code": "NA", "prefix": "+264" },
              { "name": "Naoero", "code": "NR", "prefix": "+674" },
              { "name": "नेपाल", "code": "NP", "prefix": "+977" },
              { "name": "Nederland", "code": "NL", "prefix": "+31" },
              { "name": "Nouvelle-Calédonie", "code": "NC", "prefix": "+687" },
              { "name": "New Zealand / Aotearoa", "code": "NZ", "prefix": "+64" },
              { "name": "Nicaragua", "code": "NI", "prefix": "+505" },
              { "name": "Niger", "code": "NE", "prefix": "+227" },
              { "name": "Nigeria", "code": "NG", "prefix": "+234" },
              { "name": "Niuē", "code": "NU", "prefix": "+683" },
              { "name": "Norfolk Island", "code": "NF", "prefix": "+672" },
              { "name": "Северна Македонија", "code": "MK", "prefix": "+389" },
              { "name": "Northern Mariana Islands", "code": "MP", "prefix": "+1-670" },
              { "name": "Norge", "code": "NO", "prefix": "+47" },
              { "name": "عُمان", "code": "OM", "prefix": "+968" },
              { "name": "پاکستان", "code": "PK", "prefix": "+92" },
              { "name": "Belau", "code": "PW", "prefix": "+680" },
              { "name": "فلسطين", "code": "PS", "prefix": "+970" },
              { "name": "Panamá", "code": "PA", "prefix": "+507" },
              { "name": "Papua Niugini", "code": "PG", "prefix": "+675" },
              { "name": "Paraguay", "code": "PY", "prefix": "+595" },
              { "name": "Perú", "code": "PE", "prefix": "+51" },
              { "name": "Pilipinas", "code": "PH", "prefix": "+63" },
              { "name": "Pitcairn Islands", "code": "PN", "prefix": "+64" },
              { "name": "Polska", "code": "PL", "prefix": "+48" },
              { "name": "Portugal", "code": "PT", "prefix": "+351" },
              { "name": "Puerto Rico", "code": "PR", "prefix": "+1-787" },
              { "name": "قطر", "code": "QA", "prefix": "+974" },
              { "name": "La Réunion", "code": "RE", "prefix": "+262" },
              { "name": "România", "code": "RO", "prefix": "+40" },
              { "name": "Россия", "code": "RU", "prefix": "+7" },
              { "name": "Rwanda", "code": "RW", "prefix": "+250" },
              { "name": "Saint-Barthélemy", "code": "BL", "prefix": "+590" },
              { "name": "Saint Helena, Ascension and Tristan da Cunha", "code": "SH", "prefix": "+290" },
              { "name": "Saint Kitts and Nevis", "code": "KN", "prefix": "+1-869" },
              { "name": "Saint Lucia", "code": "LC", "prefix": "+1-758" },
              { "name": "Saint-Martin", "code": "MF", "prefix": "+590" },
              { "name": "Saint-Pierre-et-Miquelon", "code": "PM", "prefix": "+508" },
              { "name": "Saint Vincent and the Grenadines", "code": "VC", "prefix": "+1-784" },
              { "name": "Sāmoa", "code": "WS", "prefix": "+685" },
              { "name": "San Marino", "code": "SM", "prefix": "+378" },
              { "name": "São Tomé e Príncipe", "code": "ST", "prefix": "+239" },
              { "name": "المملكة العربية السعودية", "code": "SA", "prefix": "+966" },
              { "name": "Sénégal", "code": "SN", "prefix": "+221" },
              { "name": "Србија", "code": "RS", "prefix": "+381" },
              { "name": "Sesel", "code": "SC", "prefix": "+248" },
              { "name": "Sierra Leone", "code": "SL", "prefix": "+232" },
              { "name": "Singapore", "code": "SG", "prefix": "+65" },
              { "name": "Sint Maarten", "code": "SX", "prefix": "+1-721" },
              { "name": "Slovensko", "code": "SK", "prefix": "+421" },
              { "name": "Slovenija", "code": "SI", "prefix": "+386" },
              { "name": "Solomon Islands", "code": "SB", "prefix": "+677" },
              { "name": "Soomaaliya", "code": "SO", "prefix": "+252" },
              { "name": "South Africa", "code": "ZA", "prefix": "+27" },
              { "name": "South Georgia and the South Sandwich Islands", "code": "GS", "prefix": "+500" },
              { "name": "South Sudan", "code": "SS", "prefix": "+211" },
              { "name": "España", "code": "ES", "prefix": "+34" },
              { "name": "ශ්‍රී ලංකාව / இலங்கை", "code": "LK", "prefix": "+94" },
              { "name": "السودان", "code": "SD", "prefix": "+249" },
              { "name": "Suriname", "code": "SR", "prefix": "+597" },
              { "name": "Svalbard og Jan Mayen", "code": "SJ", "prefix": "+47" },
              { "name": "Sverige", "code": "SE", "prefix": "+46" },
              { "name": "Schweiz / Suisse / Svizzera", "code": "CH", "prefix": "+41" },
              { "name": "سوريا", "code": "SY", "prefix": "+963" },
              { "name": "臺灣", "code": "TW", "prefix": "+886" },
              { "name": "Тоҷикистон", "code": "TJ", "prefix": "+992" },
              { "name": "Tanzania", "code": "TZ", "prefix": "+255" },
              { "name": "ประเทศไทย", "code": "TH", "prefix": "+66" },
              { "name": "Timor-Leste", "code": "TL", "prefix": "+670" },
              { "name": "Togo", "code": "TG", "prefix": "+228" },
              { "name": "Tokelau", "code": "TK", "prefix": "+690" },
              { "name": "Tonga", "code": "TO", "prefix": "+676" },
              { "name": "Trinidad and Tobago", "code": "TT", "prefix": "+1-868" },
              { "name": "تونس", "code": "TN", "prefix": "+216" },
              { "name": "Türkiye", "code": "TR", "prefix": "+90" },
              { "name": "Türkmenistan", "code": "TM", "prefix": "+993" },
              { "name": "Turks and Caicos Islands", "code": "TC", "prefix": "+1-649" },
              { "name": "Tuvalu", "code": "TV", "prefix": "+688" },
              { "name": "Uganda", "code": "UG", "prefix": "+256" },
              { "name": "Україна", "code": "UA", "prefix": "+380" },
              { "name": "الإمارات العربية المتحدة", "code": "AE", "prefix": "+971" },
              { "name": "United Kingdom", "code": "GB", "prefix": "+44" },
              { "name": "United States", "code": "US", "prefix": "+1" },
              { "name": "United States Minor Outlying Islands", "code": "UM", "prefix": "+1" },
              { "name": "Uruguay", "code": "UY", "prefix": "+598" },
              { "name": "Oʻzbekiston", "code": "UZ", "prefix": "+998" },
              { "name": "Vanuatu", "code": "VU", "prefix": "+678" },
              { "name": "Venezuela", "code": "VE", "prefix": "+58" },
              { "name": "Việt Nam", "code": "VN", "prefix": "+84" },
              { "name": "British Virgin Islands", "code": "VG", "prefix": "+1-284" },
              { "name": "United States Virgin Islands", "code": "VI", "prefix": "+1-340" },
              { "name": "Wallis-et-Futuna", "code": "WF", "prefix": "+681" },
              { "name": "الصحراء الغربية", "code": "EH", "prefix": "+212" },
              { "name": "اليمن", "code": "YE", "prefix": "+967" },
              { "name": "Zambia", "code": "ZM", "prefix": "+260" },
              { "name": "Zimbabwe", "code": "ZW", "prefix": "+263" }
            ]
        """.trimIndent()

        val countries: List<UiPhonePrefixModel> by lazy {
            Json.decodeFromString<List<UiPhonePrefixModel>>(countriesJson)
        }

        val defaultPrefix: UiPhonePrefixModel by lazy {
            countries.first { it.code == "SE" }
        }

        fun findByCode(code: String): UiPhonePrefixModel? =
            countries.find { it.code.equals(code, ignoreCase = true) }

        fun findByPrefix(prefix: String): UiPhonePrefixModel? =
            countries.find { it.prefix == prefix }
    }
}
