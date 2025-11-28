package com.refood.app.domain.repository

import com.refood.app.domain.model.User
import kotlinx.coroutines.flow.Flow

data class AuthResult(
    val token: String,
    val user: User
)

interface AuthRepository {
    val isLoggedIn: Flow<Boolean>
    val currentUser: Flow<User?>
    
    suspend fun login(email: String, password: String): Result<AuthResult>

    suspend fun register(
        firstName: String,
        lastName: String,
        email: String,
        phone: String,
        password: String
    ): Result<AuthResult>

    suspend fun logout()
    
    suspend fun getToken(): String?
}