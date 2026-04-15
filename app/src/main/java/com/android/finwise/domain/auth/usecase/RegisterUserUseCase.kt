package com.android.finwise.domain.auth.usecase

import com.android.finwise.domain.auth.model.user.User
import com.android.finwise.domain.auth.repository.AuthRepository

class RegisterUserUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(user: User) {
        // business rules (future: validation, analytics, etc.)
        authRepository.registerUser(user)
    }
}