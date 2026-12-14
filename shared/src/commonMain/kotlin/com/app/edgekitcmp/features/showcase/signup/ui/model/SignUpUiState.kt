package com.app.edgekitcmp.features.showcase.signup.ui.model

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import com.app.edgekitcmp.core.ui.locale.LocalAppLocale
import com.app.edgekitcmp.core.ui.model.ViewState
import com.app.edgekitcmp.core.ui.model.input.TextFieldType
import com.app.edgekitcmp.core.ui.model.input.UiDropdownItemModel
import com.app.edgekitcmp.core.ui.model.input.UiDropdownModel
import com.app.edgekitcmp.core.ui.model.input.UiPhoneFieldModel
import com.app.edgekitcmp.core.ui.model.input.UiTextFieldModel
import com.app.edgekitcmp.core.ui.model.input.base.UiInputField
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.core.ui.model.validation.Validation
import com.app.edgekitcmp.resources.Res
import com.app.edgekitcmp.resources.email_validation
import com.app.edgekitcmp.resources.full_name_validation
import com.app.edgekitcmp.resources.gen_email
import com.app.edgekitcmp.resources.gen_full_name
import com.app.edgekitcmp.resources.gen_password
import com.app.edgekitcmp.resources.gen_phone_number
import com.app.edgekitcmp.resources.password_validation
import com.app.edgekitcmp.resources.phone_validation

data class SignUpUiState(
    private val countryCode: String = LocalAppLocale.currentCountryCode,
    val isLoading: Boolean = false,
    val fields: List<UiInputField> = listOf(
        UiTextFieldModel(
            isMandatory = true,
            label = UiText.Resource(Res.string.gen_full_name),
        ),
        UiTextFieldModel(
            label = UiText.Resource(Res.string.gen_email),
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Email),
            isMandatory = true,
            validations = listOf(
                Validation.Email(UiText.Resource(Res.string.email_validation))
            )
        ),
        UiPhoneFieldModel(
            prefixModel = UiPhoneFieldModel.findByCode(countryCode) ?: UiPhoneFieldModel.defaultPrefix,
            label = UiText.Resource(Res.string.gen_phone_number),
            isMandatory = true,
            validations = listOf(
                Validation.Phone(UiText.Resource(Res.string.phone_validation))
            )
        ),
        UiTextFieldModel(
            label = UiText.Resource(Res.string.gen_password),
            isMandatory = true,
            validations = listOf(
                Validation.MinLength(
                    min = 8,
                    message = UiText.Resource(Res.string.password_validation))
            ),
            type = TextFieldType.Password
        ),
        UiDropdownModel(
            isReadOnly = true,
            label = UiText.Plain("Role"),
            items = listOf(
                UiDropdownItemModel(
                    id = "1",
                    text = UiText.Plain("User")
                ),
                UiDropdownItemModel(
                    id = "2",
                    text = UiText.Plain("Admin")
                ),
                UiDropdownItemModel(
                    id = "3",
                    text = UiText.Plain("Super admin")
                )
            )
        )
    ),
    val isTermsAndConditionsAccepted: Boolean = false
) : ViewState