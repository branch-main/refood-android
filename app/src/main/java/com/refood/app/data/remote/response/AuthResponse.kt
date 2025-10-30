package com.refood.app.data.remote.response

import com.refood.app.data.remote.dto.UserDto

data class AuthResponse(
    val user: UserDto,
    val token: String
)