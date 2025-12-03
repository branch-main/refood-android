package com.refood.app.presentation.profile

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.refood.app.presentation.auth.LoginActivity
import com.refood.app.presentation.restaurant.RestaurantDetailActivity
import com.refood.app.presentation.theme.ReFoodTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ProfileActivity : ComponentActivity() {
    private val viewModel: ProfileViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReFoodTheme {
                ProfileTabScreen(
                    profileViewModel = viewModel,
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
                    onRestaurantClick = { restaurant ->
                        val intent = Intent(this, RestaurantDetailActivity::class.java).apply {
                            putExtra(RestaurantDetailActivity.EXTRA_RESTAURANT_ID, restaurant.id)
                        }
                        startActivity(intent)
                    },
                    onOrderClick = { order ->
                        // TODO: Navigate to order detail
                    }
                )
            }
        }
    }
}