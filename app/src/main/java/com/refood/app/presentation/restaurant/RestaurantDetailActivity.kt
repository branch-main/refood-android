package com.refood.app.presentation.restaurant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.SavedStateHandle
import com.refood.app.presentation.theme.OffWhite
import com.refood.app.presentation.theme.PrimaryRed
import com.refood.app.presentation.theme.ReFoodTheme
import com.refood.app.presentation.theme.TextMedium
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class RestaurantDetailActivity : ComponentActivity() {
    
    companion object {
        const val EXTRA_RESTAURANT_ID = "restaurant_id"
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val restaurantId = intent.getIntExtra(EXTRA_RESTAURANT_ID, 0)
        
        // Pass to SavedStateHandle for ViewModel
        intent.putExtra("restaurant_id", restaurantId)
        
        setContent {
            ReFoodTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = OffWhite
                ) {
                    RestaurantDetailScreenWithViewModel(
                        restaurantId = restaurantId,
                        onBackClick = { 
                            finish()
                            @Suppress("DEPRECATION")
                            overridePendingTransition(android.R.anim.fade_in, android.R.anim.slide_out_right)
                        },
                        onSearchClick = {
                            // TODO: Navigate to search within restaurant
                        },
                        onMenuItemClick = { menuItem ->
                            // TODO: Navigate to menu item detail
                        }
                    )
                }
            }
        }
    }
}
