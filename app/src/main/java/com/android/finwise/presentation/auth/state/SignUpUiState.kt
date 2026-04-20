package com.android.finwise.presentation.auth.state

data class SignUpUiState(
    val fullName: String = "",
    val email: String = "",
    val mobile: String = "",
    val dob: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val showPassword: Boolean = false,

    val isLoading: Boolean = false,
    val error: String? = null,
    val isSubmitEnabled: Boolean = false
)
