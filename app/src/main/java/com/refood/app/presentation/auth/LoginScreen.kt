package com.refood.app.presentation.auth

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import com.refood.app.R
import com.refood.app.presentation.theme.LightGray
import com.refood.app.presentation.theme.PrimaryRed
import com.refood.app.presentation.theme.ReFoodTheme
import com.refood.app.presentation.theme.TextLight
import com.refood.app.presentation.theme.TextMedium
import com.refood.app.presentation.theme.White
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@Composable
fun LoginScreen(
    viewModel: LoginViewModel = hiltViewModel(),
    onNavigateToMain: () -> Unit,
    onNavigateToRegister: () -> Unit
) {
    val context = LocalContext.current
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current
    val state by viewModel.state.collectAsState()

    LaunchedEffect(state) {
        when (val state = state) {
            is LoginState.Success -> onNavigateToMain()
            is LoginState.Error -> {
                Toast.makeText(
                    context,
                    state.message,
                    Toast.LENGTH_LONG
                ).show()
            }
            else -> {}
        }
    }

    LoginContent(
        email = email,
        password = password,
        passwordVisible = passwordVisible,
        isLoading = state is LoginState.Loading,
        onEmailChange = { email = it },
        onPasswordChange = { password = it },
        onPasswordVisibilityToggle = { passwordVisible = !passwordVisible },
        onLoginClick = { viewModel.login(email, password) },
        onRegisterClick = onNavigateToRegister,
        onForgotPassword = {
            Toast.makeText(context, "Funcionalidad próximamente", Toast.LENGTH_SHORT).show()
        },
        focusManager = focusManager
    )
}

@Composable
private fun LoginContent(
    email: String,
    password: String,
    passwordVisible: Boolean,
    isLoading: Boolean,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onPasswordVisibilityToggle: () -> Unit,
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit,
    onForgotPassword: () -> Unit,
    focusManager: FocusManager
) {
    AuthLayout(
        title = "Bienvenido de nuevo",
        subtitle = "Ingresa tus credenciales para acceder a tu cuenta",
        fields = {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                EmailField(email, onEmailChange = onEmailChange, focusManager)
                PasswordField(
                    password,
                    passwordVisible,
                    onPasswordChange = onPasswordChange,
                    onVisibilityToggle = onPasswordVisibilityToggle,
                    onDone = { onLoginClick(); focusManager.clearFocus() },
                    focusManager
                )
                ForgotPasswordText(onClick = onForgotPassword)
            }
        },
        buttonText = if (isLoading) "Cargando..." else "Iniciar sesión",
        onButtonClick = onLoginClick,
        footer = {
            RegisterFooter(onRegisterClick = onRegisterClick)
        }
    )
}

@Composable
private fun EmailField(
    email: String,
    onEmailChange: (String) -> Unit,
    focusManager: FocusManager
) {
    TextField(
        value = email,
        onValueChange = onEmailChange,
        placeholder = { Text("Correo electrónico", color = TextLight) },
        leadingIcon = { Icon(Icons.Outlined.MailOutline, contentDescription = null, tint = if (email.isNotEmpty()) PrimaryRed else TextMedium) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
        keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) }),
        modifier = Modifier.fillMaxWidth().height(58.dp),
        colors = TextFieldDefaults.colors(focusedContainerColor = White, unfocusedContainerColor = White)
    )
}

@Composable
private fun PasswordField(
    password: String,
    visible: Boolean,
    onPasswordChange: (String) -> Unit,
    onVisibilityToggle: () -> Unit,
    onDone: () -> Unit,
    focusManager: FocusManager
) {
    TextField(
        value = password,
        onValueChange = onPasswordChange,
        placeholder = { Text("Contraseña", color = TextLight) },
        leadingIcon = { Icon(Icons.Outlined.Lock, contentDescription = null, tint = if (password.isNotEmpty()) PrimaryRed else TextMedium) },
        trailingIcon = {
            Icon(
                painter = painterResource(if (visible) R.drawable.visibility else R.drawable.visibility_off),
                contentDescription = null,
                tint = TextMedium,
                modifier = Modifier.size(20.dp).clickable { onVisibilityToggle() }
            )
        },
        visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
        keyboardActions = KeyboardActions(onDone = { onDone() }),
        modifier = Modifier.fillMaxWidth().height(58.dp),
        colors = TextFieldDefaults.colors(focusedContainerColor = White, unfocusedContainerColor = White)
    )
}

@Composable
private fun ForgotPasswordText(onClick: () -> Unit) {
    Text(
        text = "Olvidaste tu contraseña?",
        color = PrimaryRed,
        modifier = Modifier.clickable { onClick() }
    )
}

@Composable
private fun RegisterFooter(onRegisterClick: () -> Unit) {
    Row(horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        Text("No tienes una cuenta? ", color = TextMedium)
        Text(
            "Registrarse",
            color = PrimaryRed,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.clickable { onRegisterClick() }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun LoginScreenPreview() {
    val focusManager = LocalFocusManager.current
    ReFoodTheme {
        LoginContent(
            email = "usuario@example.com",
            password = "password123",
            passwordVisible = false,
            isLoading = false,
            onEmailChange = {},
            onPasswordChange = {},
            onPasswordVisibilityToggle = {},
            onLoginClick = {},
            onRegisterClick = {},
            onForgotPassword = {},
            focusManager = focusManager
        )
    }
}