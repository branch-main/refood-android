package com.refood.app.presentation.cart

import android.os.Bundle
import android.widget.Toast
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
class CartActivity : ComponentActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        setContent {
            ReFoodTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = OffWhite
                ) {
                    CartScreen(
                        onBackClick = {
                            finish()
                            @Suppress("DEPRECATION")
                            overridePendingTransition(
                                android.R.anim.fade_in,
                                android.R.anim.slide_out_right
                            )
                        },
                        onCheckout = {
                            Toast.makeText(
                                this,
                                "Checkout en desarrollo",
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        onContinueShopping = {
                            finish()
                        }
                    )
                }
            }
        }
    }
}
