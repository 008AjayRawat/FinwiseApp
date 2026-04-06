package com.android.finwise.domain.model

import java.sql.Date
import java.time.temporal.TemporalAmount

data class Transaction(
    val title: String,
    val date: String,
    val type: String,
    val amount: String,
    val isPositive: Boolean
)
