package com.android.smartexpensesplitter.domain.model

data class Settlement(
    val from: String,
    val to: String,
    val amount: Double
)