package com.refood.app.presentation

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import com.refood.app.presentation.welcome.WelcomeActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        startActivity(Intent(this, WelcomeActivity::class.java))
        finish()
    }
}