package com.refood.app.data.repository

import com.refood.app.BuildConfig
import com.refood.app.data.local.SessionManager
import com.refood.app.data.remote.api.AuthApiService
import com.refood.app.data.remote.request.LoginRequest
import com.refood.app.data.remote.request.RegisterRequest
import com.refood.app.domain.model.User
import com.refood.app.domain.repository.AuthRepository
import com.refood.app.domain.repository.AuthResult
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val api: AuthApiService,
    private val sessionManager: SessionManager
) : AuthRepository {
    
    override val isLoggedIn: Flow<Boolean> = sessionManager.isLoggedIn
    override val currentUser: Flow<User?> = sessionManager.currentUser

    override suspend fun login(email: String, password: String): Result<AuthResult> {
        return try {
            if (BuildConfig.USE_MOCK_DATA) {
                // Mock login
                delay(1000)
                if (email.contains("@") && password.length >= 6) {
                    val user = User(
                        id = 1,
                        firstName = "Usuario",
                        lastName = "Demo",
                        email = email,
                        phone = "999999999",
                        image = null,
                        role = "customer"
                    )
                    val token = "mock_token_${System.currentTimeMillis()}"
                    sessionManager.saveSession(token, user)
                    Result.success(AuthResult(token, user))
                } else {
                    Result.failure(Exception("Credenciales inválidas"))
                }
            } else {
                // Real API call
                val response = api.login(LoginRequest(email, password))
                val user = User(
                    id = response.user.id,
                    firstName = response.user.firstName,
                    lastName = response.user.lastName,
                    email = response.user.email,
                    phone = response.user.phone,
                    image = response.user.image,
                    role = response.user.role
                )
                sessionManager.saveSession(response.token, user)
                Result.success(AuthResult(response.token, user))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun register(
        firstName: String,
        lastName: String,
        email: String,
        phone: String,
        password: String
    ): Result<AuthResult> {
        return try {
            if (BuildConfig.USE_MOCK_DATA) {
                // Mock register
                delay(1000)
                val user = User(
                    id = 1,
                    firstName = firstName,
                    lastName = lastName,
                    email = email,
                    phone = phone,
                    image = null,
                    role = "customer"
                )
                val token = "mock_token_${System.currentTimeMillis()}"
                sessionManager.saveSession(token, user)
                Result.success(AuthResult(token, user))
            } else {
                // Real API call
                val response = api.register(
                    RegisterRequest(
                        firstName = firstName,
                        lastName = lastName,
                        email = email,
                        phone = phone,
                        password = password,
                        password2 = password
                    )
                )
                val user = User(
                    id = response.user.id,
                    firstName = response.user.firstName,
                    lastName = response.user.lastName,
                    email = response.user.email,
                    phone = response.user.phone,
                    image = response.user.image,
                    role = response.user.role
                )
                sessionManager.saveSession(response.token, user)
                Result.success(AuthResult(response.token, user))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun logout() {
        try {
            if (!BuildConfig.USE_MOCK_DATA) {
                val token = sessionManager.getToken()
                if (token != null) {
                    api.logout("Token $token")
                }
            }
        } catch (_: Exception) {
            // Ignore logout API errors
        } finally {
            sessionManager.clearSession()
        }
    }
    
    override suspend fun getToken(): String? {
        return sessionManager.getToken()
    }
}