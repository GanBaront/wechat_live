package com.ganbaront.wechatlive.feature.intercom.model

data class NearbyIntercomChannel(
    val id: String,
    val memberCount: Int,
    val speakingCount: Int,
    val lastSeenAt: Long
)