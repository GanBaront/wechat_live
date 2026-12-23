package com.ganbaront.wechatlive.core.data.repository

import kotlinx.coroutines.flow.Flow
import com.ganbaront.wechatlive.core.data.model.ConnectionMode

interface ConnectionSettingsRepository {
    val connectionMode: Flow<ConnectionMode>
    suspend fun setConnectionMode(mode: ConnectionMode)
}
