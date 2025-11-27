package com.refood.app.presentation.home

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.refood.app.presentation.theme.OffWhite
import com.refood.app.presentation.theme.ReFoodTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReFoodTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = OffWhite
                ) {
                    HomeScreen(
                        onRestaurantClick = { restaurant ->
                            // TODO: Navigate to restaurant detail
                        },
                        onSearchClick = {
                            // TODO: Navigate to search
                        },
                        onNotificationsClick = {
                            // TODO: Navigate to notifications
                        },
                        onProfileClick = {
                            // TODO: Navigate to profile
                        }
                    )
                }
            }
        }
    }
}
