package com.android.smartexpensesplitter.domain.model

import java.util.UUID

data class Expense(
    val id: String = UUID.randomUUID().toString(),
    val payer: String,
    val amount: Double
)