package com.bernardols.auth

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.bernardols.designsystem.components.PawButton
import com.bernardols.designsystem.components.PawOutlineButton
import com.bernardols.designsystem.components.PawTextButton
import com.bernardols.designsystem.theme.PawPaddings
import com.bernardols.designsystem.theme.PawSpacing

@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
    onLoginSuccess:() -> Unit,
    onBiometricClick: () -> Unit
) {
    LoginContent(
        email = viewModel.email,
        password = viewModel.password,
        onEmailChanged = { viewModel.onEmailChange(it) },
        onPasswordChanged = { viewModel.onPasswordChange(it) },
        onLoginClick = { viewModel.simulateLogin(onLoginSuccess) },
        onBiometricClick = onBiometricClick
    )
}

@Composable
fun LoginContent(
    email: String,
    password: String,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onLoginClick: () -> Unit,
    onBiometricClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(PawPaddings.defaultMargin)
        ) {
            Text(
                "PawPay",
                style = MaterialTheme.typography.displayLarge
            )
            Spacer(modifier = Modifier.height(PawSpacing.extraLarge))
            OutlinedTextField(
                value = email,
                onValueChange = onEmailChanged,
                label = { Text("E-mail") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(PawSpacing.medium))
            OutlinedTextField(
                value = password,
                onValueChange = onPasswordChanged,
                label = { Text("Password")},
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(PawSpacing.large))

            PawButton(
                text = "Entrar com senha",
                onClick = onLoginClick
            )

            Spacer(modifier = Modifier.height(PawSpacing.mediumSmall))

            PawTextButton(
                text = "Entrar com Biometria",
                onClick = onBiometricClick,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Preview
@Composable
fun LoginScreenPreview() {
    LoginContent(
        email = "teste@pawpay.com",
        password = "123",
        onEmailChanged = {},
        onPasswordChanged = {},
        onLoginClick = {},
        onBiometricClick = {}
    )
}

