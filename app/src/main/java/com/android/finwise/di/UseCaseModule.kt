package com.android.finwise.di

import com.android.finwise.domain.auth.repository.AuthRepository
import com.android.finwise.domain.auth.usecase.AuthenticateUserUseCase
import com.android.finwise.domain.auth.usecase.RegisterUserUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
object UseCaseModule {

    @Provides
    fun provideUseCases(
        authRepository: AuthRepository
    ): RegisterUserUseCase {
        return RegisterUserUseCase(authRepository)
    }

    @Provides
    fun provideAuthenticateUserUseCase(
        authRepository: AuthRepository
    ): AuthenticateUserUseCase {
        return AuthenticateUserUseCase(authRepository)
    }

}