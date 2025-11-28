package com.refood.app.data.remote.request

import com.google.gson.annotations.SerializedName

data class RegisterRequest(
    val email: String,
    val password: String,
    @SerializedName("password2")
    val password2: String,
    @SerializedName("user_type")
    val userType: String = "consumer",
    @SerializedName("first_name")
    val firstName: String,
    @SerializedName("last_name")
    val lastName: String,
    val phone: String
)