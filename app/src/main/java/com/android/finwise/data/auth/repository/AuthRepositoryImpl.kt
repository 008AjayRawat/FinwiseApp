package com.android.finwise.data.auth.repository

import com.android.finwise.data.auth.local.dao.UserDao
import com.android.finwise.data.auth.mapper.toEntity
import com.android.finwise.domain.auth.model.user.User
import com.android.finwise.domain.auth.repository.AuthRepository

class AuthRepositoryImpl(
    private val userDao: UserDao
) : AuthRepository {

    override suspend fun registerUser(user: User) {
        userDao.insertUser(user.toEntity())
    }
}