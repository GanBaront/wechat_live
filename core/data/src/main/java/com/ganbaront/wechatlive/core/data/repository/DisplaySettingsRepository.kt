package com.ganbaront.wechatlive.core.data.repository

import kotlinx.coroutines.flow.Flow
import com.ganbaront.wechatlive.core.model.AppFontScale
import com.ganbaront.wechatlive.core.model.AppLanguage
import com.ganbaront.wechatlive.core.model.AppTheme
import com.ganbaront.wechatlive.core.model.DisplaySettings

interface DisplaySettingsRepository {
    val settings: Flow<DisplaySettings>
    suspend fun saveFontScale(fontScale: AppFontScale)
    suspend fun saveTheme(theme: AppTheme)
    suspend fun saveLanguage(language: AppLanguage)
}
