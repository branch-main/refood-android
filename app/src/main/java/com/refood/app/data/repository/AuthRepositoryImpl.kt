package com.refood.app.data.repository

import com.refood.app.data.remote.api.AuthApiService
import com.refood.app.data.remote.request.LoginRequest
import com.refood.app.data.remote.request.RegisterRequest
import com.refood.app.domain.repository.AuthRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val api: AuthApiService,
) : AuthRepository {

    override suspend fun login(email: String, password: String): String {
        val response = api.login(
            LoginRequest(email, password)
        )
        return response.token
    }

    override suspend fun register(
        firstName: String,
        lastName: String,
        email: String,
        phone: String,
        password: String
    ): String {
        val response = api.register(
            RegisterRequest(
                email,
                password,
                "consumer",
                firstName,
                lastName,
                phone
            )
        )
        return response.token
    }

    override suspend fun logout() {
        api.logout("TEST")
    }
}