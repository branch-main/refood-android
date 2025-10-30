package com.refood.app.presentation.about

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.refood.app.R
import com.refood.app.presentation.theme.ReFoodTheme

class AboutActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ReFoodTheme {
                AboutScreen(
                    onBackClick = {
                        finish()
                        overridePendingTransition(R.anim.fade_in, R.anim.slide_out_left)
                    }
                )
            }
        }
    }
}