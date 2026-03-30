package com.android.smartexpensesplitter.presentation.state

import com.android.smartexpensesplitter.domain.model.Expense
import com.android.smartexpensesplitter.domain.model.Participant
import com.android.smartexpensesplitter.domain.model.Settlement

data class UiState(
    val participants: List<Participant> = emptyList(),
    val expenses: List<Expense> = emptyList(),
    val settlement: List<Settlement> = emptyList(),
    val showAddExpenseSheet: Boolean = false
)