package com.refood.app.presentation.profile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.refood.app.R
import com.refood.app.presentation.theme.ReFoodTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class EditProfileActivity : ComponentActivity() {
    private val viewModel: EditProfileViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val profile = ProfileData(
            name = intent.getStringExtra("profile_name") ?: "",
            email = intent.getStringExtra("profile_email") ?: "",
            phone = intent.getStringExtra("profile_phone") ?: "",
            foodSavedKg = intent.getIntExtra("profile_food_saved", 0),
            profileImageUrl = null
        )

        setContent {
            ReFoodTheme {
                EditProfileScreen(
                    profile = profile,
                    viewModel = viewModel,
                    onBack = {
                        finish()
                        overridePendingTransition(R.anim.fade_in, R.anim.slide_out_left)
                    },
                    onSaveSuccess = {
                        finish()
                        overridePendingTransition(R.anim.fade_in, R.anim.slide_out_left)
                    }
                )
            }
        }
    }
}