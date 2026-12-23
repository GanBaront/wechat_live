package com.ganbaront.wechatlive.core.data.repository

import kotlinx.coroutines.flow.Flow
import com.ganbaront.wechatlive.core.model.Gender
import com.ganbaront.wechatlive.core.model.UserProfile

interface ProfileRepository {
    fun observeProfile(): Flow<UserProfile?>
    fun observeQrCodeStyleIndex(): Flow<Int>
    fun getProfile(): UserProfile?
    fun requireProfile(): UserProfile
    fun requireUserId(): String
    suspend fun saveProfile(profile: UserProfile)
    suspend fun saveQrCodeStyleIndex(index: Int)
    suspend fun updateProfile(
        nickname: String? = null,
        gender: Gender? = null,
        signature: String? = null,
        avatarPath: String? = null
    )
    suspend fun hasProfile(): Boolean
}
