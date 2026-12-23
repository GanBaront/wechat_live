package com.ganbaront.wechatlive.feature.contacts.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import com.ganbaront.wechatlive.feature.contacts.data.repository.AddFriendRepositoryImpl
import com.ganbaront.wechatlive.feature.contacts.data.repository.ContactRepositoryImpl
import com.ganbaront.wechatlive.feature.contacts.data.repository.FriendRequestRepositoryImpl
import com.ganbaront.wechatlive.feature.contacts.data.repository.RadarDiscoveryRepositoryImpl
import com.ganbaront.wechatlive.feature.contacts.domain.repository.AddFriendRepository
import com.ganbaront.wechatlive.feature.contacts.domain.repository.ContactRepository
import com.ganbaront.wechatlive.feature.contacts.domain.repository.FriendRequestRepository
import com.ganbaront.wechatlive.feature.contacts.domain.repository.RadarDiscoveryRepository

@Module
@InstallIn(SingletonComponent::class)
interface ContactsRepositoryModule {
    @Binds @Singleton fun bindContactRepository(impl: ContactRepositoryImpl): ContactRepository
    @Binds @Singleton fun bindAddFriendRepository(impl: AddFriendRepositoryImpl): AddFriendRepository
    @Binds @Singleton fun bindFriendRequestRepository(impl: FriendRequestRepositoryImpl): FriendRequestRepository
    @Binds @Singleton fun bindRadarRepository(impl: RadarDiscoveryRepositoryImpl): RadarDiscoveryRepository
}
