package com.app.edgekitcmp.core.ui.component.input

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.adamglin.phosphoricons.BoldGroup
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.bold.User
import com.adamglin.phosphoricons.bold.X
import com.adamglin.phosphoricons.regular.Eye
import com.adamglin.phosphoricons.regular.EyeClosed
import com.adamglin.phosphoricons.regular.MagnifyingGlass
import com.app.edgekitcmp.core.ui.component.input.base.BaseInputField
import com.app.edgekitcmp.core.ui.component.input.base.BaseInputWrapper
import com.app.edgekitcmp.core.ui.model.input.TextFieldType
import com.app.edgekitcmp.core.ui.model.input.UiTextFieldModel
import com.app.edgekitcmp.core.ui.model.text.UiText
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme

@Composable
fun CustomTextField(
    model: UiTextFieldModel,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    onSubmit: (() -> Unit)? = null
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
        TextFieldType.Search -> model.value.isNotEmpty()
    }

    BaseInputWrapper(
        label = model.label,
        hasError = model.hasError,
        error = model.error,
        modifier = modifier
    ) {
        BaseInputField(
            model = model,
            modifier = Modifier
                .fillMaxWidth()
                .then(
                    if (model.singleLine) Modifier else Modifier.height(200.dp)
                )
            ,
            onValueChange = {
                if (it.length <= (model.maxLength ?: Int.MAX_VALUE)) {
                    onValueChange(it)
                }
            },
            keyboardOptions = model.keyboardOptions,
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
            visualTransformation = if (model.isPassword && !isPasswordVisible.value) PasswordVisualTransformation() else VisualTransformation.None,
            onSubmit = onSubmit
        )
    }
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
                value = "Text",
                enabled = false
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
                value = "Text",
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
                value = "Text",
                label = UiText.Plain("Title"),
                error = UiText.Plain("Error"),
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
                value = "password",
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
                value = "Search word"
            ),
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
