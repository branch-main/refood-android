package com.refood.app.presentation.home

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.refood.app.R
import com.refood.app.data.remote.interceptor.AuthEvent
import com.refood.app.domain.repository.CartRepository
import com.refood.app.presentation.auth.LoginActivity
import com.refood.app.presentation.cart.CartActivity
import com.refood.app.presentation.profile.EditProfileActivity
import com.refood.app.presentation.profile.OrderDetailActivity
import com.refood.app.presentation.restaurant.RestaurantDetailActivity
import com.refood.app.presentation.theme.OffWhite
import com.refood.app.presentation.theme.ReFoodTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class HomeActivity : ComponentActivity() {

    @Inject
    lateinit var cartRepository: CartRepository
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LaunchedEffect(Unit) {
                AuthEvent.unauthorizedEvent.collect {
                    val intent = Intent(this@HomeActivity, LoginActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    }
                    startActivity(intent)
                    finish()
                }
            }
            ReFoodTheme {
                val cart by cartRepository.cartFlow.collectAsState(initial = com.refood.app.domain.model.Cart())
                
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = OffWhite
                ) {
                    MainScreen(
                        onRestaurantClick = { restaurant ->
                            val intent = Intent(this, RestaurantDetailActivity::class.java).apply {
                                putExtra(RestaurantDetailActivity.EXTRA_RESTAURANT_ID, restaurant.id)
                            }
                            startActivity(intent)
                            @Suppress("DEPRECATION")
                            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
                        },
                        onSearchClick = {
                            // TODO: Navigate to search
                        },
                        onCartClick = {
                            startActivity(Intent(this, CartActivity::class.java))
                            @Suppress("DEPRECATION")
                            overridePendingTransition(R.anim.slide_up_in, R.anim.fade_out)
                        },
                        onEditProfile = { profile ->
                            val intent = Intent(this, EditProfileActivity::class.java).apply {
                                putExtra("profile_name", profile.name)
                                putExtra("profile_email", profile.email)
                                putExtra("profile_phone", profile.phone)
                                putExtra("profile_food_saved", profile.foodSavedKg)
                            }
                            startActivity(intent)
                        },
                        onLogout = {
                            val intent = Intent(this, LoginActivity::class.java)
                            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                            startActivity(intent)
                            finish()
                        },
                        onOrderClick = { order ->
                            val intent = Intent(this, OrderDetailActivity::class.java).apply {
                                putExtra(OrderDetailActivity.EXTRA_ORDER_ID, order.id)
                            }
                            startActivity(intent)
                            @Suppress("DEPRECATION")
                            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
                        },
                        onTermsClick = {
                            startActivity(Intent(this, com.refood.app.presentation.legal.TermsActivity::class.java))
                        },
                        onPrivacyClick = {
                            startActivity(Intent(this, com.refood.app.presentation.legal.PrivacyActivity::class.java))
                        },
                        cartItemCount = cart.itemCount
                    )
                }
            }
        }
    }
}
