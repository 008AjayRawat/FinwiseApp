package com.android.finwise.presentation.state

data class LaunchUiState(
    var isLoading: Boolean = false,
    var error: String? = null
)