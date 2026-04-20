package com.android.finwise.domain.auth.repository

import com.android.finwise.domain.auth.request.AuthenticationRequest
import com.android.finwise.domain.auth.model.user.User
import com.android.finwise.domain.common.result.Result

interface AuthRepository {
    suspend fun registerUser(user: User)

    suspend fun authenticateUser(
        authenticationRequest: AuthenticationRequest
    ): Result<User?>
}