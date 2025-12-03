package com.refood.app.presentation.legal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.refood.app.presentation.theme.ReFoodTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class TermsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReFoodTheme {
                TermsScreen(onBack = { finish() })
            }
        }
    }
}

@AndroidEntryPoint
class PrivacyActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReFoodTheme {
                PrivacyScreen(onBack = { finish() })
            }
        }
    }
}
