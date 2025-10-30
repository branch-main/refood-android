package com.refood.app.domain.repository

interface AuthRepository {
    suspend fun login(email: String, password: String): String

    suspend fun register(
        firstName: String,
        lastName: String,
        email: String,
        phone: String,
        password: String
    ): String

    suspend fun logout()
}