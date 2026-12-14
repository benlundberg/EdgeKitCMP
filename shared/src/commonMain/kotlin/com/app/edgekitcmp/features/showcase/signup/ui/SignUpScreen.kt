package com.app.edgekitcmp.features.showcase.signup.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import com.app.edgekitcmp.core.ui.component.button.CustomButton
import com.app.edgekitcmp.core.ui.component.input.CustomDropdown
import com.app.edgekitcmp.core.ui.component.input.CustomPhoneField
import com.app.edgekitcmp.core.ui.component.input.CustomTextField
import com.app.edgekitcmp.core.ui.component.loading.CustomLoading
import com.app.edgekitcmp.core.ui.component.scaffold.CustomScaffold
import com.app.edgekitcmp.core.ui.model.input.UiDropdownModel
import com.app.edgekitcmp.core.ui.model.input.UiPhoneFieldModel
import com.app.edgekitcmp.core.ui.model.input.UiTextFieldModel
import com.app.edgekitcmp.core.ui.model.input.base.UiInputField
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme
import com.app.edgekitcmp.features.showcase.signup.ui.model.SignUpUiState
import com.app.edgekitcmp.resources.Res
import com.app.edgekitcmp.resources.privacy_and_policy_link
import com.app.edgekitcmp.resources.sign_up_title
import com.app.edgekitcmp.resources.terms_and_conditions
import com.app.edgekitcmp.resources.terms_and_conditions_link
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SignUpScreen(
    viewModel: SignUpViewModel = koinViewModel(),
    onBack: () -> Unit,
) {
    val state by viewModel.stateFlow.collectAsState()

    CustomScaffold(
        title = stringResource(Res.string.sign_up_title),
        onBack = onBack,
        snackbarEventFlow = viewModel.eventsFlow
    ) {
        if (state.isLoading) CustomLoading()
        else {
            SignUpContent(
                onFieldChange = viewModel::onFieldChange,
                onSubmit = viewModel::onSignUp,
                fields = state.fields,
                isTermsChecked = state.isTermsAndConditionsAccepted,
                onTermsCheckedChanged = viewModel::onAcceptTermsChanged
            )
        }
    }
}

@Composable
private fun SignUpContent(
    onFieldChange: (UiInputField, Any) -> Unit,
    onSubmit: () -> Unit,
    fields: List<UiInputField>,
    isTermsChecked: Boolean,
    onTermsCheckedChanged: (Boolean) -> Unit
) {
    Column {
        Column(
            modifier = Modifier
                .padding(AppTheme.spacings.m)
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.l)
        ) {
            fields.forEach { field ->
                when (field) {
                    is UiTextFieldModel -> {
                        CustomTextField(
                            model = field,
                            onValueChange = { onFieldChange(field, it) }
                        )
                    }

                    is UiPhoneFieldModel -> {
                        CustomPhoneField(
                            model = field,
                            onPrefixChanged = { onFieldChange(field, it) },
                            onPhoneNumberChanged = { onFieldChange(field, it) }
                        )
                    }

                    is UiDropdownModel -> {
                        CustomDropdown(
                            model = field,
                            onItemSelected = { onFieldChange(field, it) }
                        )
                    }
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = isTermsChecked,
                    onCheckedChange = onTermsCheckedChanged,
                    modifier = Modifier
                        .align(Alignment.CenterVertically)
                )

                TermsText(
                    onTermsClick = {},
                    onPrivacyClick = {}
                )
            }
        }

        CustomButton(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppTheme.spacings.m),
            label = stringResource(Res.string.sign_up_title),
            onClick = onSubmit
        )
    }
}

@Composable
fun TermsText(
    onTermsClick: () -> Unit,
    onPrivacyClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val terms = stringResource(Res.string.terms_and_conditions_link)
    val privacy = stringResource(Res.string.privacy_and_policy_link)
    val full = stringResource(Res.string.terms_and_conditions, terms, privacy)

    val linkStyles = TextLinkStyles(
        style = SpanStyle(
            color = AppTheme.color.primary,
            fontWeight = FontWeight.SemiBold,
            textDecoration = TextDecoration.Underline,
        ),
    )

    val text = buildAnnotatedString {
        append(full)
        addLink(full, terms, "terms", linkStyles, onTermsClick)
        addLink(full, privacy, "privacy", linkStyles, onPrivacyClick)
    }

    Text(text = text, modifier = modifier)
}

private fun AnnotatedString.Builder.addLink(
    full: String,
    part: String,
    tag: String,
    styles: TextLinkStyles,
    onClick: () -> Unit,
) {
    val start = full.indexOf(part)
    if (start < 0) return   // translation dropped or changed the text, so skip instead of crashing
    addLink(
        clickable = LinkAnnotation.Clickable(tag, styles) { onClick() },
        start = start,
        end = start + part.length,
    )
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    BasePreview {
        SignUpContent(
            onFieldChange = { _, _ -> },
            onSubmit = {},
            isTermsChecked = true,
            onTermsCheckedChanged = {},
            fields = SignUpUiState().fields
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    BasePreview(darkTheme = true) {
        SignUpContent(
            onFieldChange = { _, _ -> },
            onSubmit = {},
            isTermsChecked = false,
            onTermsCheckedChanged = {},
            fields = SignUpUiState().fields
        )
    }
}