package com.refood.app.presentation.auth

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.refood.app.R
import com.refood.app.presentation.profile.ProfileActivity
import com.refood.app.presentation.theme.ReFoodTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class RegisterActivity : ComponentActivity() {
    private val viewModel: RegisterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ReFoodTheme {
                RegisterScreen(
                    viewModel = viewModel,
                    onNavigateToMain = {
                        val intent = Intent(this, ProfileActivity::class.java)
                        startActivity(intent)
                        overridePendingTransition(R.anim.fade_in, R.anim.slide_out_left)
                        finish()
                    },
                    onNavigateToLogin = {
                        finish()
                        overridePendingTransition(R.anim.fade_in, R.anim.slide_out_left)
                    }
                )
            }
        }
    }
}
