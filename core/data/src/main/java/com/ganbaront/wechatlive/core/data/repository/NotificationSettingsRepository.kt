package com.ganbaront.wechatlive.core.data.repository

import kotlinx.coroutines.flow.Flow
import com.ganbaront.wechatlive.core.notification.NotificationDisplay
import com.ganbaront.wechatlive.core.notification.NotificationSound
import com.ganbaront.wechatlive.core.playback.RingtoneSound

interface NotificationSettingsRepository {
    val msgNotificationEnabled: Flow<Boolean>
    val callNotificationEnabled: Flow<Boolean>
    val inChatSoundEnabled: Flow<Boolean>
    val inChatVibrationEnabled: Flow<Boolean>
    val notificationDisplay: Flow<NotificationDisplay>
    val notificationSound: Flow<NotificationSound>
    val ringtone: Flow<RingtoneSound>
    val ringtoneAudibleEnabled: Flow<Boolean>
    suspend fun toggleMsgNotification(enabled: Boolean)
    suspend fun toggleCallNotification(enabled: Boolean)
    suspend fun toggleInChatSound(enabled: Boolean)
    suspend fun toggleInChatVibration(enabled: Boolean)
    suspend fun setNotificationDisplay(display: NotificationDisplay)
    suspend fun setNotificationSound(sound: NotificationSound)
    suspend fun setRingtone(ringtone: RingtoneSound)
    suspend fun toggleRingtoneAudible(enabled: Boolean)
}
