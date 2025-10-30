package com.refood.app.domain.usecase.auth

import com.refood.app.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): String {
        return authRepository.login(email, password)
    }
}