package com.android.finwise.presentation.auth.state

data class SignInUiState(
    val userNameOrEmail: String = "",
    val password: String = "",
    val showPassword: Boolean = false,

    val isLoading: Boolean = false,
    val error: String? = null
)