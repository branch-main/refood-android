package com.refood.app.presentation.auth

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.refood.app.presentation.MainActivity
import com.refood.app.presentation.theme.ReFoodTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginActivity : ComponentActivity() {
    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ReFoodTheme {
                LoginScreen(
                    viewModel,
                    { startActivity(Intent(this, MainActivity::class.java)); finish() },
                    { startActivity(Intent(this, RegisterActivity::class.java)) }
                )
            }
        }
    }
}