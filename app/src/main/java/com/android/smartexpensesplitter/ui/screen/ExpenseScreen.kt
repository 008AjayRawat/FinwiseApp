package com.android.smartexpensesplitter.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.android.smartexpensesplitter.presentation.intent.UiIntent
import com.android.smartexpensesplitter.presentation.state.UiState
import com.android.smartexpensesplitter.ui.components.AddExpenseBottomSheet
import com.android.smartexpensesplitter.ui.components.ExpenseSection
import com.android.smartexpensesplitter.ui.components.HeaderSection
import com.android.smartexpensesplitter.ui.components.ParticipantSection

@Composable
fun ExpenseScreen(
    modifier: Modifier = Modifier,
    state: UiState,
    onIntent: (UiIntent) -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        HeaderSection()

        Spacer(modifier = Modifier.height(16.dp))

        ParticipantSection(
            participants = state.participants,
            onAddParticipant = { name ->
                onIntent(UiIntent.AddParticipant(name))
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        ExpenseSection(
            expenseList = state.expenses,
            onAddExpenseClick = { onIntent(UiIntent.ShowAddExpenseSheet) }
        )

        if (state.showAddExpenseSheet) {
            AddExpenseBottomSheet(
                participants = state.participants,
                onAdd = { name, amount -> onIntent(UiIntent.AddExpense(name, amount)) },
                onDismiss = { onIntent(UiIntent.HideAddExpenseSheet) }
            )
        }

    }

}