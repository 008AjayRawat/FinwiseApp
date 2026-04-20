package com.android.finwise.presentation.auth.intent

sealed class SignInIntent {
    data class OnUserNameOrEmailChange(val userOrEmail: String) : SignInIntent()
    data class OnPasswordChange(val password: String) : SignInIntent()

    data class OnShowPasswordToggle(val showPassword: Boolean) : SignInIntent()

    object OnLoginClick : SignInIntent()
    object OnSignUpClick : SignInIntent()
    object OnForgotPasswordClick : SignInIntent()
}