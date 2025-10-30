package com.refood.app.presentation.welcome

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.refood.app.R
import com.refood.app.presentation.auth.LoginActivity
import com.refood.app.presentation.theme.ReFoodTheme

class WelcomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ReFoodTheme {
                WelcomeScreen(
                    onTimeout = {
                        val intent = Intent(this, LoginActivity::class.java)
                        startActivity(intent)
                        overridePendingTransition(R.anim.slide_in_right, R.anim.fade_out)
                        finish()
                    }
                )
            }
        }
    }
}
