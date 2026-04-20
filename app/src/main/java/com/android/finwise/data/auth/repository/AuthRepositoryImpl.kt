package com.android.finwise.data.auth.repository

import com.android.finwise.data.auth.local.dao.UserDao
import com.android.finwise.data.auth.mapper.toDomain
import com.android.finwise.data.auth.mapper.toEntity
import com.android.finwise.domain.auth.request.AuthenticationRequest
import com.android.finwise.domain.auth.model.user.User
import com.android.finwise.domain.auth.repository.AuthRepository
import com.android.finwise.domain.common.result.Result

class AuthRepositoryImpl(
    private val userDao: UserDao
) : AuthRepository {

    override suspend fun registerUser(user: User) {
        userDao.insertUser(user.toEntity())
    }

    override suspend fun authenticateUser(
        authenticationRequest: AuthenticationRequest
    ): Result<User?> {
        return try {
            Result.Success(
                userDao.getUserByEmailAndPassword(
                    email = authenticationRequest.email,
                    password = authenticationRequest.password
                )?.toDomain()
            )
        } catch (e: Exception) {
            Result.Error(e.message ?: "DB error")
        }
    }
}