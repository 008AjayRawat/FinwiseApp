package com.android.smartexpensesplitter.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.android.smartexpensesplitter.domain.model.Expense
import com.android.smartexpensesplitter.domain.model.Participant

@Composable
fun ExpenseSection(
    expenseList: List<Expense>,
    onAddExpenseClick: () -> Unit
) {

    Column {

        Text(
            text = "Expenses",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(Modifier.height(8.dp))

        ExpenseList(expenseList)

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = onAddExpenseClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Expense")
        }

    }

}


@Composable
fun ExpenseList(
    expenseList: List<Expense>
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(expenseList) { item ->
            ExpenseItem(item)
        }


    }
}

@Composable
fun ExpenseItem(
    expense: Expense
) {
    Card(modifier = Modifier.fillMaxWidth()) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(expense.payer)
            Text("₹${expense.amount}")
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddExpenseBottomSheet(
    participants: List<Participant>,
    onAdd: (String, Double) -> Unit,
    onDismiss: () -> Unit
) {

    var expanded by remember { mutableStateOf(false) }
    var selectedPayer by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }


    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = "Add Expense",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                TextField(
                    value = selectedPayer,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Select Payer") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                    },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    participants.forEach {
                        DropdownMenuItem(
                            text = { Text(it.name) },
                            onClick = {
                                selectedPayer = it.name
                                expanded = false
                            }
                        )
                    }
                }

            }


            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = amount,
                onValueChange = { amount = it },
                placeholder = { Text("Amount") },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    val amt = amount.toDoubleOrNull()
                    if (selectedPayer.isNullOrEmpty().not() && amt != null) {
                        onAdd(selectedPayer!!, amt)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add")
            }

        }
    }

}
