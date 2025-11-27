package com.refood.app.data.remote.dto

import com.google.gson.annotations.SerializedName

data class UserDto(
    val id: Int,
    @SerializedName("first_name")
    val firstName: String,
    @SerializedName("last_name")
    val lastName: String,
    val role: String,
    val email: String,
    val phone: String,
    val image: String?,
    @SerializedName("created_at")
    val createdAt: String,
    @SerializedName("updated_at")
    val updatedAt: String
)