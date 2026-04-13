package com.android.finwise.presentation.home.intent

import com.android.finwise.presentation.model.TransactionFilter

sealed class HomeIntent {
    data class OnFilterChanged(val filter: TransactionFilter) : HomeIntent()
}