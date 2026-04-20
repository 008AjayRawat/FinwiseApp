package com.android.finwise.presentation.auth.effect

sealed class SignUpEffect {
    object NavigateToHome : SignUpEffect()
    data class ShowError(val message: String) : SignUpEffect()
}