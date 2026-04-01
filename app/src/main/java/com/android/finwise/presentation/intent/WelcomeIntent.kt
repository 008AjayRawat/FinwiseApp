package com.android.finwise.presentation.intent

sealed class WelcomeIntent {
    object OnLoginClick : WelcomeIntent()
    object OnSignUpClick : WelcomeIntent()
    object OnForgotPasswordClick : WelcomeIntent()
}