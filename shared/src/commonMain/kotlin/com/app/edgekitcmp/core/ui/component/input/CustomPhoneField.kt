package com.app.edgekitcmp.core.ui.component.input

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.app.edgekitcmp.core.ui.component.input.base.BaseInputField
import com.app.edgekitcmp.core.ui.component.input.base.BaseInputWrapper
import com.app.edgekitcmp.core.ui.component.label.asFlagEmoji
import com.app.edgekitcmp.core.ui.model.input.UiDropdownItemModel
import com.app.edgekitcmp.core.ui.model.input.UiDropdownModel
import com.app.edgekitcmp.core.ui.model.input.UiPhoneFieldModel
import com.app.edgekitcmp.core.ui.model.input.UiPhonePrefixModel
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme

@Composable
fun CustomPhoneField(
    model: UiPhoneFieldModel,
    onPrefixChanged: (UiPhonePrefixModel) -> Unit,
    onPhoneNumberChanged: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    BaseInputWrapper(
        label = model.label,
        hasError = model.hasError,
        error = model.error,
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.s)
        ) {
            Box(
                modifier = Modifier.width(135.dp)
            ) {
                CustomDropdown(
                    model = UiDropdownModel(
                        selectedItem = UiDropdownItemModel(
                            id = model.prefixModel.countryCode ?: "",
                            text = UiText.Plain(model.prefixModel.countryCode?.let { "${it.asFlagEmoji()} ${model.prefixModel.phonePrefix}" }
                                ?: "")
                        ),
                        items = UiPhoneFieldModel.selectablePrefixes.map { item ->
                            UiDropdownItemModel(
                                id = item.countryCode ?: "",
                                text = UiText.Plain(item.countryCode?.let { "${it.asFlagEmoji()} ${item.phonePrefix}" }
                                    ?: "")
                            )
                        },
                        isReadyOnly = true
                    ),
                    onItemSelected = { item ->
                        onPrefixChanged(
                            UiPhonePrefixModel(
                                countryCode = item.id,
                                phonePrefix = UiPhoneFieldModel.selectablePrefixes.find { it.countryCode == item.id }?.phonePrefix
                            )
                        )
                    },
                    isFullWidth = false
                )
            }

            BaseInputField(
                model = model,
                onValueChange = onPhoneNumberChanged,
                modifier = Modifier.weight(1f),
                keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Phone)
            )
        }
    }
}

@Composable
private fun PhoneFieldPreviewContent() {
    Box(modifier = Modifier.padding(AppTheme.spacings.m)) {
        CustomPhoneField(
            model = UiPhoneFieldModel(
                label = UiText.Plain("Phone number"),
                prefixModel = UiPhonePrefixModel(
                    countryCode = "SE",
                    phonePrefix = "+46"
                )
            ),
            onPhoneNumberChanged = {},
            onPrefixChanged = {},
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun PhoneLightPreview() {
    BasePreview {
        PhoneFieldPreviewContent()
    }
}

@Composable
@Preview(showBackground = true)
private fun PhoneDarkPreview() {
    BasePreview(darkTheme = true) {
        PhoneFieldPreviewContent()
    }
}