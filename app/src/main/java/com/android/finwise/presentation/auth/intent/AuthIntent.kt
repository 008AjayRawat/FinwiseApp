package com.android.finwise.presentation.auth.intent

sealed class AuthIntent {
    object OnLoginClick : AuthIntent()
    object OnSignUpClick : AuthIntent()
    object OnForgotPasswordClick : AuthIntent()
}


sealed class SignUpIntent {
    data class OnFullNameChange(val fullName: String) : SignUpIntent()
    data class OnEmailChange(val email: String) : SignUpIntent()
    data class OnMobileChange(val mobile: String) : SignUpIntent()
    data class OnDobChange(val dob: String) : SignUpIntent()
    data class OnPasswordChange(val password: String) : SignUpIntent()
    data class OnConfirmPasswordChange(val confirmPassword: String) : SignUpIntent()

    object OnSignUpClick : SignUpIntent()
}