package com.ganbaront.wechatlive.feature.profile.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import com.ganbaront.wechatlive.core.data.repository.ProfileRepository
import com.ganbaront.wechatlive.feature.profile.data.repository.ProfileRepositoryImpl

@Module
@InstallIn(SingletonComponent::class)
interface ProfileRepositoryModule {
    @Binds @Singleton fun bindProfileRepository(impl: ProfileRepositoryImpl): ProfileRepository
}
