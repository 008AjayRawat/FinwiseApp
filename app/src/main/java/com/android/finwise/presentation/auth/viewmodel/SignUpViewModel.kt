package com.android.finwise.presentation.auth.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.android.finwise.domain.auth.model.user.User
import com.android.finwise.domain.auth.usecase.RegisterUserUseCase
import com.android.finwise.presentation.auth.effect.SignUpEffect
import com.android.finwise.presentation.auth.intent.SignUpIntent
import com.android.finwise.presentation.auth.state.SignUpUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val registerUserUseCase: RegisterUserUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(SignUpUiState())
    val state: StateFlow<SignUpUiState> = _state

    private val _effect = Channel<SignUpEffect>()
    val effect = _effect.receiveAsFlow()


    fun onEvent(event: SignUpIntent) {
        when (event) {
            is SignUpIntent.OnFullNameChange -> {
                updateState { copy(fullName = event.fullName) }
            }

            is SignUpIntent.OnEmailChange -> {
                updateState { copy(email = event.email) }
            }

            is SignUpIntent.OnMobileChange -> {
                updateState { copy(mobile = event.mobile) }
            }

            is SignUpIntent.OnDobChange -> {
                updateState { copy(dob = event.dob) }
            }

            is SignUpIntent.OnPasswordChange -> {
                updateState { copy(password = event.password) }
            }

            is SignUpIntent.OnConfirmPasswordChange -> {
                updateState { copy(confirmPassword = event.confirmPassword) }
            }

            is SignUpIntent.OnSignUpClick -> {
                onSubmit()
            }
        }
    }

    private fun updateState(update: SignUpUiState.() -> SignUpUiState) {
        _state.update {
            val newState = it.update().copy()
            newState.copy(isSubmitEnabled = validate(newState))
        }
    }

    private fun validate(state: SignUpUiState): Boolean {
        return state.fullName.isNotBlank() &&
                state.email.contains("@") &&
                state.password.length >= 6 &&
                state.password == state.confirmPassword
    }

    private fun onSubmit() {
        val currentState = _state.value

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            try {
                val user = User(
                    fullName = currentState.fullName,
                    email = currentState.email,
                    mobile = currentState.mobile,
                    dob = currentState.dob,
                    password = currentState.password
                )

                registerUserUseCase.invoke(user)

                _effect.send(SignUpEffect.NavigateToHome)

            } catch (e: Exception) {
                _effect.send(SignUpEffect.ShowError("something went wrong"))
            } finally {
                _state.update { it.copy(isLoading = false) }
            }
        }
    }

}