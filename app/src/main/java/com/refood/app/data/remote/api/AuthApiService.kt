package com.refood.app.data.remote.api

import com.refood.app.data.remote.request.LoginRequest
import com.refood.app.data.remote.request.RegisterRequest
import com.refood.app.data.remote.response.AuthResponse
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface AuthApiService {
    @POST("auth/register/")
    suspend fun register(@Body request: RegisterRequest): AuthResponse

    @POST("auth/login/")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @POST("auth/logout/")
    suspend fun logout(@Header("Authorization") token: String)
}
