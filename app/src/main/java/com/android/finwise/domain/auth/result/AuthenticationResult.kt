package com.android.finwise.domain.auth.result

import com.android.finwise.domain.auth.model.user.User

sealed class AuthenticationResult {
    data class Success(val user: User? = null) : AuthenticationResult()
    data class Error(val message: String) : AuthenticationResult()

    object InvalidCredentials : AuthenticationResult()
}
