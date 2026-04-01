package com.android.finwise.domain.model

import androidx.compose.runtime.Stable

@Stable
data class AppProgressBarUiState(
    val progress: Float,
    val amount: String
)
