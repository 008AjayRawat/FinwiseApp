package com.android.finwise.presentation.state

data class AuthUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val isLoginEnabled: Boolean = false
)
