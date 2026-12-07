package com.app.edgekitcmp.features.showcase.login.ui

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.app.edgekitcmp.core.ui.component.button.ButtonStyle
import com.app.edgekitcmp.core.ui.component.button.CustomButton
import com.app.edgekitcmp.core.ui.component.input.CustomTextField
import com.app.edgekitcmp.core.ui.component.loading.CustomLoading
import com.app.edgekitcmp.core.ui.component.scaffold.CustomScaffold
import com.app.edgekitcmp.core.ui.model.input.UiTextFieldModel
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme
import com.app.edgekitcmp.features.showcase.login.ui.model.LoginUiState
import com.app.edgekitcmp.resources.Res
import com.app.edgekitcmp.resources.gen_continue
import com.app.edgekitcmp.resources.gen_login
import com.app.edgekitcmp.resources.login_success_message
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun LoginScreen(
    viewModel: LoginViewModel = koinViewModel(),
    onBack: () -> Unit
) {
    val state by viewModel.stateFlow.collectAsState()

    CustomScaffold(
        title = stringResource(Res.string.gen_login),
        onBack = onBack,
        snackbarEventFlow = viewModel.eventsFlow,
    ) {
        if (state.isLoading) CustomLoading()
        else if (state.loginSuccess) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(AppTheme.spacings.m),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
                ) {
                    Text(
                        text = stringResource(Res.string.login_success_message),
                        style = MaterialTheme.typography.titleLarge,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                    CustomButton(
                        label = stringResource(Res.string.gen_continue),
                        onClick = onBack,
                        buttonStyle = ButtonStyle.Text,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        } else {
            LoginContent(
                email = state.email,
                password = state.password,
                onEmailChanged = viewModel::onEmailChanged,
                onPasswordChanged = viewModel::onPasswordChanged,
                onLogin = viewModel::onLogin
            )
        }
    }
}

@Composable
fun LoginContent(
    email: UiTextFieldModel,
    password: UiTextFieldModel,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onLogin: () -> Unit
) {
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(AppTheme.spacings.m)
            .imePadding()
            .verticalScroll(rememberScrollState())
            .pointerInput(Unit) {
                detectTapGestures(onTap = { focusManager.clearFocus() })
            },
        verticalArrangement = Arrangement.Center
    ) {
        CustomTextField(
            model = email,
            onValueChange = onEmailChanged
        )
        Spacer(modifier = Modifier.height(AppTheme.spacings.l))
        CustomTextField(
            model = password,
            onValueChange = onPasswordChanged,
            onSubmit = { focusManager.clearFocus() }
        )
        Spacer(modifier = Modifier.height(AppTheme.spacings.l))
        CustomButton(
            label = stringResource(Res.string.gen_login),
            onClick = {
                focusManager.clearFocus()
                onLogin()
            },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun LoginPreviewContent() {
    val state = LoginUiState()
    LoginContent(
        email = state.email,
        password = state.password,
        onEmailChanged = {},
        onPasswordChanged = {},
        onLogin = {}
    )
}

@Composable
@Preview(showBackground = true)
private fun LoginLightPreview() {
    BasePreview {
        LoginPreviewContent()
    }
}

@Composable
@Preview(showBackground = true)
private fun LoginDarkPreview() {
    BasePreview(darkTheme = true) {
        LoginPreviewContent()
    }
}