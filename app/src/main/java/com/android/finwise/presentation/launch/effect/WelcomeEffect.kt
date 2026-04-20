package com.android.finwise.presentation.launch.effect

sealed class WelcomeEffect {
    object NavigateToLogin : WelcomeEffect()
    object NavigateToSignUp : WelcomeEffect()
    object NavigateToSignUpForgotPassword : WelcomeEffect()
    data class ShowError(val message: String) : WelcomeEffect()
}