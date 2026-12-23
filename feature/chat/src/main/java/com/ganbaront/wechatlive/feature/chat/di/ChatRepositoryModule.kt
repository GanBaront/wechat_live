package com.ganbaront.wechatlive.feature.chat.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import com.ganbaront.wechatlive.core.data.repository.TemporaryChatRepository
import com.ganbaront.wechatlive.feature.chat.data.repository.ChatSessionRepositoryImpl
import com.ganbaront.wechatlive.feature.chat.data.repository.MessageRepositoryImpl
import com.ganbaront.wechatlive.feature.chat.data.repository.TemporaryChatRepositoryImpl
import com.ganbaront.wechatlive.feature.chat.domain.repository.ChatSessionRepository
import com.ganbaront.wechatlive.feature.chat.domain.repository.MessageRepository

@Module
@InstallIn(SingletonComponent::class)
interface ChatRepositoryModule {
    @Binds @Singleton fun bindChatSessionRepository(impl: ChatSessionRepositoryImpl): ChatSessionRepository
    @Binds @Singleton fun bindMessageRepository(impl: MessageRepositoryImpl): MessageRepository
    @Binds
    @Singleton
    fun bindTemporaryChatRepository(impl: TemporaryChatRepositoryImpl): TemporaryChatRepository
}
