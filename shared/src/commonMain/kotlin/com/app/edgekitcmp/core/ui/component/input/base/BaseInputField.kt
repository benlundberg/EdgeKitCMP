package com.app.edgekitcmp.core.ui.component.input.base

import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.VisualTransformation
import com.app.edgekitcmp.core.ui.component.label.asString
import com.app.edgekitcmp.core.ui.model.input.base.UiInputField
import com.app.edgekitcmp.core.ui.theme.AppTheme

@Composable
fun BaseInputField(
    model: UiInputField,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    onSubmit: (() -> Unit)? = null,
    visualTransformation: VisualTransformation = VisualTransformation.None
) {
    OutlinedTextField(
        modifier = modifier,
        value = model.value,
        singleLine = model.singleLine,
        onValueChange = onValueChange,
        placeholder = model.placeholder?.let {
            {
                Text(
                    text = it.asString(),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        },
        colors = colors(),
        isError = model.hasError,
        keyboardOptions = keyboardOptions,
        textStyle = MaterialTheme.typography.bodyLarge,
        keyboardActions = KeyboardActions(
            onDone = {
                onSubmit?.invoke()
            },
            onSearch = {
                onSubmit?.invoke()
            }
        ),
        visualTransformation = visualTransformation,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        readOnly = model.isReadyOnly,
        enabled = model.enabled
    )
}

@Composable
private fun colors(): TextFieldColors {
    val customColors = if (AppTheme.isDarkTheme) {
        CustomTextFieldColors(
            containerColor = AppTheme.color.gray600,
            textColor = AppTheme.color.white,
            placeholderColor = AppTheme.color.gray100,
            cursorColor = AppTheme.color.primary,
            errorColor = AppTheme.color.red,
            disabledContainerColor = AppTheme.color.gray200,
            disabledTextColor = AppTheme.color.gray500
        )
    } else {
        CustomTextFieldColors(
            containerColor = AppTheme.color.white,
            textColor = AppTheme.color.black,
            placeholderColor = AppTheme.color.gray500,
            cursorColor = AppTheme.color.primary,
            errorColor = AppTheme.color.red,
            disabledContainerColor = AppTheme.color.gray200,
            disabledTextColor = AppTheme.color.gray500
        )
    }

    return OutlinedTextFieldDefaults.colors(
        cursorColor = customColors.cursorColor,
        focusedBorderColor = customColors.containerColor,
        focusedLabelColor = customColors.textColor,
        focusedContainerColor = customColors.containerColor,
        focusedPlaceholderColor = customColors.placeholderColor,
        focusedTextColor = customColors.textColor,
        focusedTrailingIconColor = customColors.textColor,
        focusedLeadingIconColor = customColors.textColor,
        unfocusedBorderColor = customColors.containerColor,
        unfocusedLabelColor = customColors.textColor,
        unfocusedContainerColor = customColors.containerColor,
        unfocusedTextColor = customColors.textColor,
        unfocusedPlaceholderColor = customColors.placeholderColor,
        unfocusedLeadingIconColor = customColors.textColor,
        unfocusedTrailingIconColor = customColors.textColor,
        errorBorderColor = customColors.errorColor,
        errorCursorColor = customColors.errorColor,
        errorLabelColor = customColors.errorColor,
        errorContainerColor = customColors.containerColor,
        errorTextColor = customColors.errorColor,
        errorPlaceholderColor = customColors.errorColor,
        errorLeadingIconColor = customColors.errorColor,
        errorTrailingIconColor = customColors.errorColor,
        disabledBorderColor = customColors.disabledContainerColor,
        disabledContainerColor = customColors.disabledContainerColor,
        disabledLabelColor = customColors.disabledTextColor,
        disabledTextColor = customColors.disabledTextColor,
        disabledPlaceholderColor = customColors.disabledTextColor,
        disabledLeadingIconColor = customColors.disabledTextColor,
        disabledTrailingIconColor = customColors.disabledTextColor,
    )
}

private data class CustomTextFieldColors(
    val containerColor: Color,
    val textColor: Color,
    val placeholderColor: Color,
    val cursorColor: Color,
    val errorColor: Color,
    val disabledContainerColor: Color,
    val disabledTextColor: Color
)