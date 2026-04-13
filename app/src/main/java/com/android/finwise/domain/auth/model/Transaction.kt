package com.android.finwise.domain.auth.model


data class Transaction(
    val title: String,
    val date: String,
    val type: String,
    val amount: String,
    val isPositive: Boolean
)
