package com.android.finwise.presentation.launch.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.android.finwise.presentation.launch.effect.WelcomeEffect
import com.android.finwise.presentation.launch.intent.WelcomeIntent
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch


class WelcomeViewModel : ViewModel() {

    private val _effect = Channel<WelcomeEffect>()
    val effect = _effect.receiveAsFlow()


    fun onEvent(event: WelcomeIntent) {
        when (event) {

            is WelcomeIntent.OnLoginClick -> {
                onLoginClick()
            }

            is WelcomeIntent.OnSignUpClick -> {
                onSignUpClick()
            }

            is WelcomeIntent.OnForgotPasswordClick -> {
                onForgotPasswordClick()
            }

        }
    }

    private fun onLoginClick() {
        viewModelScope.launch {
            _effect.send(WelcomeEffect.NavigateToLogin)
        }
    }

    private fun onSignUpClick() {
        viewModelScope.launch {
            _effect.send(WelcomeEffect.NavigateToSignUp)
        }
    }

    private fun onForgotPasswordClick() {
        viewModelScope.launch {
            _effect.send(WelcomeEffect.NavigateToSignUpForgotPassword)
        }
    }


}