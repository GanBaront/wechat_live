package com.ganbaront.wechatlive.core.data.model

import kotlinx.serialization.Serializable

@Serializable
enum class ReceiptType {
    Delivered,
    Read,
    Recalled,
    Blocked,
    NotFriend,
    InvalidSignature
}
