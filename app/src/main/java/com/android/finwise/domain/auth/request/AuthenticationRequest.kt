package com.android.finwise.domain.auth.request

data class AuthenticationRequest(
    val email: String,
    val password: String
)