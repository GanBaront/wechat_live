package com.ganbaront.wechatlive.core.data.repository

import kotlinx.coroutines.flow.Flow
import com.ganbaront.wechatlive.core.data.model.RadarBeacon

interface RadarDiscoveryRepository {
    val nearbyUsers: Flow<List<RadarBeacon>>
    fun startDiscovery()
    fun stopDiscovery()
}
