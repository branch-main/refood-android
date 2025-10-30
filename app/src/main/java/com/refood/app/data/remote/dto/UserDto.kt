package com.refood.app.data.remote.dto

import com.google.gson.annotations.SerializedName

data class UserDto(
    val id: Int,
    @SerializedName("first_name")
    val firstName: String,
    @SerializedName("last_name")
    val lastName: String,
    @SerializedName("user_type")
    val userType: String,
    val email: String,
    val phone: String,
    @SerializedName("profile_image")
    val image: String?,
    @SerializedName("created_at")
    val createdAt: String
)