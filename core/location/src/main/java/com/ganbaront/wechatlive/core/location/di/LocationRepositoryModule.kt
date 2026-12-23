package com.ganbaront.wechatlive.core.location.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import com.ganbaront.wechatlive.core.location.repository.LocationRepository
import com.ganbaront.wechatlive.core.location.repository.LocationRepositoryImpl

@Module
@InstallIn(SingletonComponent::class)
interface LocationRepositoryModule {
    @Binds @Singleton fun bindLocationRepository(impl: LocationRepositoryImpl): LocationRepository
}
