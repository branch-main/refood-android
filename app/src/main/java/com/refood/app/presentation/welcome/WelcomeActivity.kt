package com.refood.app.presentation.welcome

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope
import com.refood.app.R
import com.refood.app.data.local.SessionManager
import com.refood.app.presentation.auth.LoginActivity
import com.refood.app.presentation.home.HomeActivity
import com.refood.app.presentation.theme.ReFoodTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class WelcomeActivity : ComponentActivity() {
    
    @Inject
    lateinit var sessionManager: SessionManager
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ReFoodTheme {
                WelcomeScreen(
                    onTimeout = {
                        checkSessionAndNavigate()
                    }
                )
            }
        }
    }
    
    private fun checkSessionAndNavigate() {
        lifecycleScope.launch {
            val isLoggedIn = sessionManager.isLoggedIn.first()
            val intent = if (isLoggedIn) {
                Intent(this@WelcomeActivity, HomeActivity::class.java)
            } else {
                Intent(this@WelcomeActivity, LoginActivity::class.java)
            }
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.fade_out)
            finish()
        }
    }
}
