package com.ganbaront.wechatlive.core.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import com.ganbaront.wechatlive.core.network.messaging.SignalingDispatcher
import com.ganbaront.wechatlive.core.network.service.call.CallServiceModule
import com.ganbaront.wechatlive.core.network.service.notification.NotificationServiceModule
import com.ganbaront.wechatlive.feature.call.manager.SignalingManager
import com.ganbaront.wechatlive.service.call.CallProtocolHandler
import com.ganbaront.wechatlive.service.notification.NotificationHandler

@Module
@InstallIn(SingletonComponent::class)
interface ServiceBindingModule {

    @Binds
    @Singleton
    fun bindSignalingDispatcher(impl: SignalingManager): SignalingDispatcher

    @Binds
    @Singleton
    fun bindCallServiceModule(impl: CallProtocolHandler): CallServiceModule

    @Binds
    @Singleton
    fun bindNotificationServiceModule(impl: NotificationHandler): NotificationServiceModule
}
