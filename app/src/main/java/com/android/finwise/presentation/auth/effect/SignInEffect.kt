package com.android.finwise.presentation.auth.effect

sealed class SignInEffect {
    object NavigateToHome : SignInEffect()
    object NavigateToSignUp : SignInEffect()
    object NavigateToForgotPassword : SignInEffect()

    data class ShowError(val message: String) : SignInEffect()
}