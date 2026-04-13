package com.android.finwise.presentation.launch.intent

sealed class WelcomeIntent {
    object OnLoginClick : WelcomeIntent()
    object OnSignUpClick : WelcomeIntent()
    object OnForgotPasswordClick : WelcomeIntent()
}