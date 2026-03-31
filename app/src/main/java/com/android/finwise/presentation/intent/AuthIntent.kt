package com.android.finwise.presentation.intent

sealed class AuthIntent {
    object OnLoginClick : AuthIntent()
    object OnSignUpClick : AuthIntent()
    object OnForgotPasswordClick : AuthIntent()
}