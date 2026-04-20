package com.android.finwise.presentation.auth.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.android.finwise.domain.auth.request.AuthenticationRequest
import com.android.finwise.domain.auth.result.AuthenticationResult
import com.android.finwise.domain.auth.usecase.AuthenticateUserUseCase
import com.android.finwise.presentation.auth.effect.SignInEffect
import com.android.finwise.presentation.auth.intent.SignInIntent
import com.android.finwise.presentation.auth.state.SignInUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignInViewModel @Inject constructor(
    private val authenticateUserUseCase: AuthenticateUserUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(SignInUiState())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<SignInEffect>(replay = 0, extraBufferCapacity = 1)
    val effect = _effect.asSharedFlow()


    fun onEvent(event: SignInIntent) {
        when (event) {

            is SignInIntent.OnUserNameOrEmailChange -> {
                updateState { copy(userNameOrEmail = event.userOrEmail) }
            }

            is SignInIntent.OnPasswordChange -> {
                updateState { copy(password = event.password) }
            }

            is SignInIntent.OnShowPasswordToggle -> {
                updateState { copy(showPassword = event.showPassword) }
            }

            is SignInIntent.OnLoginClick -> onLoginClick()

            is SignInIntent.OnSignUpClick -> onSignUpClick()

            is SignInIntent.OnForgotPasswordClick -> onForgotPasswordClick()

        }
    }

    private fun updateState(update: SignInUiState.() -> SignInUiState) {
        _state.update { it.update() }
    }

    private fun onLoginClick() {
        val currentState = _state.value

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            try {
                val result = authenticateUserUseCase.invoke(
                    AuthenticationRequest(
                        email = currentState.userNameOrEmail,
                        password = currentState.password
                    )
                )

                when (result) {
                    is AuthenticationResult.Success -> {
                        _effect.emit(SignInEffect.NavigateToHome)
                    }

                    is AuthenticationResult.InvalidCredentials -> {
                        _effect.emit(SignInEffect.ShowError("Invalid username/email or password. Please try again."))
                    }

                    is AuthenticationResult.Error -> {
                        _effect.emit(SignInEffect.ShowError(result.message))
                    }
                }

            } catch (e: Exception) {

            } finally {
                _state.update { it.copy(isLoading = false) }
            }
        }
    }

    private fun onSignUpClick() {
        viewModelScope.launch {
            _effect.emit(SignInEffect.NavigateToSignUp)
        }
    }

    private fun onForgotPasswordClick() {
        viewModelScope.launch {
            _effect.emit(SignInEffect.NavigateToForgotPassword)
        }
    }

}