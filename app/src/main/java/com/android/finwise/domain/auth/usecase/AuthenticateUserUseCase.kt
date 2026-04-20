package com.android.finwise.domain.auth.usecase

import com.android.finwise.domain.auth.request.AuthenticationRequest
import com.android.finwise.domain.auth.model.user.User
import com.android.finwise.domain.auth.repository.AuthRepository
import com.android.finwise.domain.auth.result.AuthenticationResult
import com.android.finwise.domain.common.result.Result

class AuthenticateUserUseCase(
    private val authRepository: AuthRepository
) {
    suspend fun invoke(
        authenticationRequest: AuthenticationRequest
    ): AuthenticationResult {
        return when (val result = authRepository.authenticateUser(authenticationRequest)) {
            is Result.Success -> {
                result.data?.let { user ->
                    AuthenticationResult.Success(user)
                } ?: run {
                    AuthenticationResult.InvalidCredentials
                }
            }

            is Result.Error -> {
                AuthenticationResult.Error("Something went wrong")
            }
        }
    }
}