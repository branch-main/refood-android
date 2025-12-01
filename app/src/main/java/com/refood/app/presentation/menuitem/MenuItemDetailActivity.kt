package com.refood.app.presentation.menuitem

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import com.refood.app.R
import com.refood.app.domain.repository.CartRepository
import com.refood.app.presentation.theme.OffWhite
import com.refood.app.presentation.theme.ReFoodTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MenuItemDetailActivity : ComponentActivity() {
    
    @Inject
    lateinit var cartRepository: CartRepository
    
    companion object {
        const val EXTRA_MENU_ITEM_ID = "menu_item_id"
        const val EXTRA_RESTAURANT_ID = "restaurant_id"
        const val EXTRA_RESTAURANT_NAME = "restaurant_name"
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val menuItemId = intent.getIntExtra(EXTRA_MENU_ITEM_ID, 0)
        val restaurantId = intent.getIntExtra(EXTRA_RESTAURANT_ID, 0)
        val restaurantName = intent.getStringExtra(EXTRA_RESTAURANT_NAME) ?: ""
        
        setContent {
            ReFoodTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = OffWhite
                ) {
                    MenuItemDetailScreenWithViewModel(
                        menuItemId = menuItemId,
                        onBackClick = {
                            finish()
                            @Suppress("DEPRECATION")
                            overridePendingTransition(R.anim.fade_in, R.anim.slide_down_out)
                        },
                        onAddToCart = { menuItem, quantity, selectedChoices, specialInstructions ->
                            lifecycleScope.launch {
                                cartRepository.addItem(
                                    menuItem = menuItem,
                                    quantity = quantity,
                                    selectedChoices = selectedChoices,
                                    specialInstructions = specialInstructions,
                                    restaurantId = restaurantId,
                                    restaurantName = restaurantName
                                )
                            }
                            Toast.makeText(
                                this,
                                "${quantity}x ${menuItem.name} agregado al carrito",
                                Toast.LENGTH_SHORT
                            ).show()
                            finish()
                            @Suppress("DEPRECATION")
                            overridePendingTransition(R.anim.fade_in, R.anim.slide_down_out)
                        }
                    )
                }
            }
        }
    }
}
