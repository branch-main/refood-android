package com.refood.app.domain.usecase.auth

import com.refood.app.domain.repository.AuthRepository
import com.refood.app.domain.repository.AuthResult
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): Result<AuthResult> {
        return authRepository.login(email, password)
    }
}