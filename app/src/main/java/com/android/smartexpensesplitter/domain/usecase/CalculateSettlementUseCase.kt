package com.android.smartexpensesplitter.domain.usecase

import com.android.smartexpensesplitter.domain.model.Expense
import com.android.smartexpensesplitter.domain.model.Participant
import com.android.smartexpensesplitter.domain.model.Settlement

class CalculateSettlementUseCase {
    operator fun invoke(
        participants: List<Participant>,
        expenses: List<Expense>
    ): List<Settlement> {

        if (participants.isEmpty() || expenses.isEmpty()) return emptyList()

        val totalExpense = expenses.sumOf { it.amount }
        val splitAmount = totalExpense / participants.size

        // Calculate each person's balance
        val balanceMap = mutableMapOf<String, Double>()

        participants.forEach { participant ->
            balanceMap[participant.name] = -splitAmount
        }

        expenses.forEach { expense ->
            balanceMap[expense.payer] =
                balanceMap.getOrDefault(expense.payer, 0.0) + expense.amount
        }

        val creditors = mutableListOf<Pair<String, Double>>() // should receive
        val debtors = mutableListOf<Pair<String, Double>>()   // should pay

        balanceMap.forEach { (name, balance) ->
            when {
                balance > 0 -> creditors.add(name to balance)
                balance < 0 -> debtors.add(name to -balance)
            }
        }

        val settlements = mutableListOf<Settlement>()

        var i = 0
        var j = 0

        while (i < debtors.size && j < creditors.size) {
            val (debtorName, debt) = debtors[i]
            val (creditorName, credit) = creditors[j]

            val amount = minOf(debt, credit)

            settlements.add(
                Settlement(
                    from = debtorName,
                    to = creditorName,
                    amount = amount
                )
            )

            debtors[i] = debtorName to (debt - amount)
            creditors[j] = creditorName to (credit - amount)

            if (debtors[i].second == 0.0) i++
            if (creditors[j].second == 0.0) j++
        }

        return settlements
    }
}