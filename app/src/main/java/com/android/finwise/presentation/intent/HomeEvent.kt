package com.android.finwise.presentation.intent

import com.android.finwise.presentation.model.TransactionFilter

sealed class HomeEvent {
    data class OnFilterChanged(val filter: TransactionFilter) : HomeEvent()
}