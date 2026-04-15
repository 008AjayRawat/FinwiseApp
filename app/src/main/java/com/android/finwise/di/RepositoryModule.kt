package com.android.finwise.di

import com.android.finwise.data.auth.local.dao.UserDao
import com.android.finwise.data.auth.repository.AuthRepositoryImpl
import com.android.finwise.domain.auth.repository.AuthRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    fun provideAuthRepository(
        userDao: UserDao
    ): AuthRepository {
        return AuthRepositoryImpl(userDao)
    }
}