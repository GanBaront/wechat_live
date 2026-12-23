package com.ganbaront.wechatlive.feature.settings.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import com.ganbaront.wechatlive.feature.settings.data.repository.ChatSettingsRepositoryImpl
import com.ganbaront.wechatlive.feature.settings.data.repository.ConnectionSettingsRepositoryImpl
import com.ganbaront.wechatlive.feature.settings.data.repository.DisplaySettingsRepositoryImpl
import com.ganbaront.wechatlive.feature.settings.data.repository.NotificationSettingsRepositoryImpl
import com.ganbaront.wechatlive.feature.settings.data.repository.PrivacySettingsRepositoryImpl
import com.ganbaront.wechatlive.feature.settings.domain.repository.ChatSettingsRepository
import com.ganbaront.wechatlive.feature.settings.domain.repository.ConnectionSettingsRepository
import com.ganbaront.wechatlive.feature.settings.domain.repository.DisplaySettingsRepository
import com.ganbaront.wechatlive.feature.settings.domain.repository.NotificationSettingsRepository
import com.ganbaront.wechatlive.feature.settings.domain.repository.PrivacySettingsRepository

@Module
@InstallIn(SingletonComponent::class)
interface SettingsRepositoryModule {
    @Binds @Singleton fun bindDisplaySettingsRepository(impl: DisplaySettingsRepositoryImpl): DisplaySettingsRepository
    @Binds @Singleton fun bindChatSettingsRepository(impl: ChatSettingsRepositoryImpl): ChatSettingsRepository
    @Binds @Singleton fun bindNotificationSettingsRepository(impl: NotificationSettingsRepositoryImpl): NotificationSettingsRepository
    @Binds @Singleton fun bindPrivacySettingsRepository(impl: PrivacySettingsRepositoryImpl): PrivacySettingsRepository
    @Binds @Singleton fun bindConnectionSettingsRepository(impl: ConnectionSettingsRepositoryImpl): ConnectionSettingsRepository
}
