package com.android.smartexpensesplitter.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.android.smartexpensesplitter.domain.model.Expense
import com.android.smartexpensesplitter.domain.model.Participant
import com.android.smartexpensesplitter.domain.usecase.CalculateSettlementUseCase
import com.android.smartexpensesplitter.presentation.intent.UiIntent
import com.android.smartexpensesplitter.presentation.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class ExpenseViewModel : ViewModel() {

    private val calculateSettlementUseCase = CalculateSettlementUseCase()

    private val _state = MutableStateFlow(UiState())
    val state: StateFlow<UiState> = _state

    fun onIntent(intent: UiIntent) {
        when (intent) {
            is UiIntent.AddParticipant -> {
                val updated = _state.value.participants + Participant(name = intent.name)
                _state.update {
                    it.copy(participants = updated)
                }
            }

            is UiIntent.ShowAddExpenseSheet -> {
                _state.update { it.copy(showAddExpenseSheet = true) }
            }

            is UiIntent.HideAddExpenseSheet -> {
                _state.update { it.copy(showAddExpenseSheet = false) }
            }

            is UiIntent.AddExpense -> {
                val updatedExpenses = _state.value.expenses + Expense(
                    payer = intent.payer,
                    amount = intent.amount
                )

                val settlements = calculateSettlementUseCase.invoke(
                    participants = _state.value.participants,
                    expenses = updatedExpenses
                )

                _state.update {
                    it.copy(
                        expenses = updatedExpenses,
                        settlement = settlements,
                        showAddExpenseSheet = false
                    )
                }
            }
        }
    }


}