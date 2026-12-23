package com.ganbaront.wechatlive.core.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStoreFile
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import com.ganbaront.wechatlive.core.common.di.ChatSettingsDataStore
import com.ganbaront.wechatlive.core.common.di.ConnectionSettingsDataStore
import com.ganbaront.wechatlive.core.common.di.DisplaySettingsDataStore
import com.ganbaront.wechatlive.core.common.di.NotificationSettingsDataStore
import com.ganbaront.wechatlive.core.common.di.PrivacySettingsDataStore
import com.ganbaront.wechatlive.core.common.di.ProfileDataStore

@Module
@InstallIn(SingletonComponent::class)
object DataStoreModule {

    @Provides
    @Singleton
    @ProfileDataStore
    fun provideProfileDataStore(@ApplicationContext context: Context): DataStore<Preferences> =
        PreferenceDataStoreFactory.create(
            produceFile = { context.preferencesDataStoreFile("user_profile") }
        )

    @Provides
    @Singleton
    @DisplaySettingsDataStore
    fun provideDisplaySettingsDataStore(@ApplicationContext context: Context): DataStore<Preferences> =
        PreferenceDataStoreFactory.create(
            produceFile = { context.preferencesDataStoreFile("display_settings") }
        )

    @Provides
    @Singleton
    @ChatSettingsDataStore
    fun provideChatSettingsDataStore(@ApplicationContext context: Context): DataStore<Preferences> =
        PreferenceDataStoreFactory.create(
            produceFile = { context.preferencesDataStoreFile("chat_settings") }
        )

    @Provides
    @Singleton
    @NotificationSettingsDataStore
    fun provideNotificationSettingsDataStore(@ApplicationContext context: Context): DataStore<Preferences> =
        PreferenceDataStoreFactory.create(
            produceFile = { context.preferencesDataStoreFile("notification_settings") }
        )

    @Provides
    @Singleton
    @PrivacySettingsDataStore
    fun providePrivacySettingsDataStore(@ApplicationContext context: Context): DataStore<Preferences> =
        PreferenceDataStoreFactory.create(
            produceFile = { context.preferencesDataStoreFile("privacy_settings") }
        )

    @Provides
    @Singleton
    @ConnectionSettingsDataStore
    fun provideConnectionSettingsDataStore(@ApplicationContext context: Context): DataStore<Preferences> =
        PreferenceDataStoreFactory.create(
            produceFile = { context.preferencesDataStoreFile("connection_settings") }
        )

    @Provides
    @Singleton
    fun provideAllDataStores(
        @ProfileDataStore profile: DataStore<Preferences>,
        @ChatSettingsDataStore chat: DataStore<Preferences>,
        @NotificationSettingsDataStore notification: DataStore<Preferences>,
        @PrivacySettingsDataStore privacy: DataStore<Preferences>,
        @ConnectionSettingsDataStore connection: DataStore<Preferences>
    ): Set<DataStore<Preferences>> = setOf(
        profile, chat, notification, privacy, connection
    )
}