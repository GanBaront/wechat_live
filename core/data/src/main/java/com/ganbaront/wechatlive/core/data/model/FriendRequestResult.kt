package com.ganbaront.wechatlive.core.data.model

import kotlinx.serialization.Serializable

@Serializable
enum class FriendRequestResult {
    Accepted,
    Rejected
}
