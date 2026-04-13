package com.android.finwise.domain.auth.model.user

data class User(
    val id: Long = 0,
    val fullName: String,
    val email: String,
    val mobile: String,
    val dob: String,
    val password: String
)
