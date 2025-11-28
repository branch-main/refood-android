package com.refood.app.domain.usecase.auth

import com.refood.app.domain.repository.AuthRepository
import com.refood.app.domain.repository.AuthResult
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(
        firstName: String,
        lastName: String,
        email: String,
        phone: String,
        password: String
    ): Result<AuthResult> {
        return authRepository.register(
            firstName,
            lastName,
            email,
            phone,
            password
        )
    }
}