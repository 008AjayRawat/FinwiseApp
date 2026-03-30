package com.android.smartexpensesplitter.presentation.intent

sealed class UiIntent {
    data class AddParticipant(val name: String) : UiIntent()

    object ShowAddExpenseSheet : UiIntent()
    object HideAddExpenseSheet : UiIntent()

    data class AddExpense(
        val payer: String,
        val amount: Double
    ) : UiIntent()

}