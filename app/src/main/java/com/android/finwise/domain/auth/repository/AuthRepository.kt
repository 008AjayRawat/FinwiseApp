package com.android.finwise.domain.auth.repository

import com.android.finwise.domain.auth.model.user.User

interface AuthRepository {
    suspend fun registerUser(user: User)
}