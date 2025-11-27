package com.refood.app.data.repository

import com.refood.app.data.remote.api.AuthApiService
import com.refood.app.data.remote.request.LoginRequest
import com.refood.app.data.remote.request.RegisterRequest
import com.refood.app.domain.repository.AuthRepository
import kotlinx.coroutines.delay
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val api: AuthApiService,
) : AuthRepository {

    override suspend fun login(email: String, password: String): String {
        // Mock login - simulate network delay
        delay(1000)
        if (email == "test@test.com" && password == "password") {
            return "mock_token_12345"
        }
        // For demo purposes, accept any valid-looking email/password
        if (email.contains("@") && password.length >= 6) {
            return "mock_token_${System.currentTimeMillis()}"
        }
        throw Exception("Credenciales inválidas")
    }

    override suspend fun register(
        firstName: String,
        lastName: String,
        email: String,
        phone: String,
        password: String
    ): String {
        // Mock register - simulate network delay
        delay(1000)
        return "mock_token_${System.currentTimeMillis()}"
    }

    override suspend fun logout() {
        // Mock logout
        delay(500)
    }
}