package com.refood.app.presentation.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.refood.app.presentation.MainActivity
import com.refood.app.presentation.theme.ReFoodTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class RegisterActivity : ComponentActivity() {
    private val viewModel: RegisterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        setContent {
            ReFoodTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    var firstName by remember { mutableStateOf("") }
                    var lastName by remember { mutableStateOf("") }
                    var email by remember { mutableStateOf("") }
                    var phone by remember { mutableStateOf("") }
                    var password by remember { mutableStateOf("") }
                    var confirmPassword by remember { mutableStateOf("") }
                    val state by viewModel.state.collectAsState()

                    when (val state = state) {
                        is RegisterState.Loading -> {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator()
                            }
                        }
                        is RegisterState.Success -> {
                            LaunchedEffect(state.token) {
                                Toast.makeText(
                                    this@RegisterActivity,
                                    "Registro exitoso",
                                    Toast.LENGTH_SHORT
                                ).show()
                                navigateToMain()
                            }
                        }
                        is RegisterState.Error -> {
                            LaunchedEffect(state.message) {
                                Toast.makeText(
                                    this@RegisterActivity,
                                    state.message,
                                    Toast.LENGTH_LONG
                                ).show()
                            }
                            RegisterScreen(
                                firstName = firstName,
                                lastName = lastName,
                                email = email,
                                phone = phone,
                                password = password,
                                confirmPassword = confirmPassword,
                                onFirstNameChange = { firstName = it },
                                onLastNameChange = { lastName = it },
                                onEmailChange = { email = it },
                                onPhoneChange = { if (it.length <= 9) phone = it },
                                onPasswordChange = { password = it },
                                onConfirmPasswordChange = { confirmPassword = it },
                                onRegisterClick = {
                                    viewModel.register(
                                        firstName,
                                        lastName,
                                        email,
                                        phone,
                                        password,
                                        confirmPassword
                                    )
                                },
                                onLoginClick = { finish() },
                            )
                        }
                        RegisterState.Initial -> {
                            RegisterScreen(
                                firstName = firstName,
                                lastName = lastName,
                                email = email,
                                phone = phone,
                                password = password,
                                confirmPassword = confirmPassword,
                                onFirstNameChange = { firstName = it },
                                onLastNameChange = { lastName = it },
                                onEmailChange = { email = it },
                                onPhoneChange = { if (it.length <= 9) phone = it },
                                onPasswordChange = { password = it },
                                onConfirmPasswordChange = { confirmPassword = it },
                                onRegisterClick = {
                                    viewModel.register(
                                        firstName,
                                        lastName,
                                        email,
                                        phone,
                                        password,
                                        confirmPassword
                                    )
                                },
                                onLoginClick = { finish() },
                            )
                        }
                    }
                }
            }
        }
    }

    private fun navigateToMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
