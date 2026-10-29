package com.app.edgekitcmp.core.ui.component.input

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import com.adamglin.phosphoricons.BoldGroup
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.bold.User
import com.adamglin.phosphoricons.bold.X
import com.adamglin.phosphoricons.regular.Eye
import com.adamglin.phosphoricons.regular.EyeClosed
import com.adamglin.phosphoricons.regular.MagnifyingGlass
import com.app.edgekitcmp.core.ui.component.label.asString
import com.app.edgekitcmp.core.ui.model.TextFieldType
import com.app.edgekitcmp.core.ui.model.UiText
import com.app.edgekitcmp.core.ui.model.UiTextFieldModel
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme

private data class CustomTextFieldColors(
    val containerColor: Color,
    val textColor: Color,
    val placeholderColor: Color,
    val cursorColor: Color,
    val errorColor: Color,
    val disabledContainerColor: Color,
    val disabledTextColor: Color
)

@Composable
fun CustomTextField(
    model: UiTextFieldModel,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    onSubmit: (() -> Unit)? = null,
    isReadOnly: Boolean = false
) {
    val isPasswordVisible = remember { mutableStateOf(false) }

    val showLeading = when (model.type) {
        TextFieldType.Default,
        TextFieldType.Password -> leadingIcon != null
        TextFieldType.Search -> true
    }

    val showTrailing = when (model.type) {
        TextFieldType.Default -> trailingIcon != null
        TextFieldType.Password -> true
        TextFieldType.Search -> model.text.isNotEmpty()
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.s)
    ) {
        model.label?.let {
            Text(
                text = it.asString(),
                style = MaterialTheme.typography.labelMedium
            )
        }
        OutlinedTextField(
            modifier = modifier,
            value = model.text,
            singleLine = true,
            onValueChange = {
                if (it.length <= (model.maxLength ?: Int.MAX_VALUE)) {
                    onValueChange(it)
                }
            },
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
            keyboardOptions = model.keyboardOptions,
            textStyle = MaterialTheme.typography.bodyLarge,
            keyboardActions = KeyboardActions(
                onDone = {
                    onSubmit?.invoke()
                },
                onSearch = {
                    onSubmit?.invoke()
                }
            ),
            visualTransformation = if (model.isPassword && !isPasswordVisible.value) PasswordVisualTransformation() else VisualTransformation.None,
            leadingIcon = if (showLeading) {
                {
                    when (model.type) {
                        TextFieldType.Default,
                        TextFieldType.Password -> leadingIcon?.invoke()

                        TextFieldType.Search -> Icon(
                            imageVector = RegularGroup.MagnifyingGlass,
                            contentDescription = null
                        )
                    }
                }
            } else null,
            trailingIcon = if (showTrailing) {
                {
                    when (model.type) {
                        TextFieldType.Default -> trailingIcon?.invoke()

                        TextFieldType.Password -> Icon(
                            imageVector = if (isPasswordVisible.value) RegularGroup.Eye else RegularGroup.EyeClosed,
                            contentDescription = null,
                            modifier = Modifier.clickable {
                                isPasswordVisible.value = !isPasswordVisible.value
                            }
                        )

                        TextFieldType.Search -> Icon(
                            imageVector = BoldGroup.X,
                            contentDescription = null,
                            modifier = Modifier.clickable { onValueChange("") }
                        )
                    }
                }
            } else null,
            readOnly = isReadOnly,
            enabled = enabled
        )

        AnimatedVisibility(visible = model.hasError && !model.errorText.isNullOrEmpty()) {
            Text(
                text = model.errorText ?: "",
                color = AppTheme.color.error,
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}

@Composable
private fun colors(): TextFieldColors {
    val customColors = if (AppTheme.isDarkTheme) {
        CustomTextFieldColors(
            containerColor = AppTheme.color.gray950,
            textColor = AppTheme.color.white,
            placeholderColor = AppTheme.color.gray100,
            cursorColor = AppTheme.color.primary,
            errorColor = AppTheme.color.error,
            disabledContainerColor = AppTheme.color.gray200,
            disabledTextColor = AppTheme.color.gray500
        )
    } else {
        CustomTextFieldColors(
            containerColor = AppTheme.color.white,
            textColor = AppTheme.color.black,
            placeholderColor = AppTheme.color.gray500,
            cursorColor = AppTheme.color.primary,
            errorColor = AppTheme.color.error,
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

@Composable
@Preview(showBackground = true)
private fun CustomTextFieldLightPreview() {
    BasePreview {
        PreviewContent()
    }
}

@Composable
@Preview(showBackground = true)
private fun CustomTextFieldDarkPreview() {
    BasePreview(darkTheme = true) {
        PreviewContent()
    }
}

@Composable
private fun PreviewContent() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(AppTheme.spacings.defaultPagePadding),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        CustomTextField(
            model = UiTextFieldModel(),
            onValueChange = {},
            modifier = Modifier.fillMaxWidth()
        )

        CustomTextField(
            model = UiTextFieldModel(
                placeholder = UiText.Plain("Placeholder")
            ),
            onValueChange = {},
            modifier = Modifier.fillMaxWidth()
        )

        CustomTextField(
            model = UiTextFieldModel(
                label = UiText.Plain("Title")
            ),
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                Icon(
                    imageVector = BoldGroup.X,
                    contentDescription = null
                )
            }
        )

        CustomTextField(
            model = UiTextFieldModel(
                label = UiText.Plain("Title"),
                text = "Text"
            ),
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                Icon(
                    imageVector = BoldGroup.X,
                    contentDescription = null
                )
            },
            enabled = false
        )

        CustomTextField(
            model = UiTextFieldModel(
                text = "Text",
                label = UiText.Plain("Title"),
            ),
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = {
                Icon(
                    imageVector = BoldGroup.User,
                    contentDescription = null
                )
            }
        )

        CustomTextField(
            model = UiTextFieldModel(
                text = "Text",
                label = UiText.Plain("Title"),
                errorText = "Error",
                hasError = true
            ),
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = {
                Icon(
                    imageVector = BoldGroup.User,
                    contentDescription = null
                )
            }
        )

        CustomTextField(
            model = UiTextFieldModel(
                text = "password",
                label = UiText.Plain("Password"),
                type = TextFieldType.Password
            ),
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
        )

        CustomTextField(
            model = UiTextFieldModel(
                label = UiText.Plain("Search"),
                type = TextFieldType.Search,
                text = "Search word"
            ),
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
