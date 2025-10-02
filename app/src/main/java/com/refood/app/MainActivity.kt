package com.refood.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.refood.app.ui.screens.LoginScreen
import com.refood.app.ui.screens.WelcomeScreen
import com.refood.app.ui.theme.ReFoodTheme
import androidx.compose.runtime.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReFoodTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    var showSplash by remember { mutableStateOf(true) }

                    if (showSplash) {
                        WelcomeScreen(onTimeout = { showSplash = false })
                    } else {
                        LoginScreen()
                    }
                }
            }
        }
    }
}
