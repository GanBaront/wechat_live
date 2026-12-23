package com.ganbaront.wechatlive.feature.contacts.data.repository

import jakarta.inject.Inject
import jakarta.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import com.ganbaront.wechatlive.core.data.model.RadarBeacon
import com.ganbaront.wechatlive.core.data.repository.RadarDiscoveryRepository
import com.ganbaront.wechatlive.feature.contacts.data.network.RadarDiscoveryService

@Singleton
class RadarDiscoveryRepositoryImpl @Inject constructor(
    private val service: RadarDiscoveryService
) : RadarDiscoveryRepository {

    override val nearbyUsers: Flow<List<RadarBeacon>> =
        service.discoveredBeacons.map { it.values.toList() }

    override fun startDiscovery() = service.start()

    override fun stopDiscovery() = service.stop()
}