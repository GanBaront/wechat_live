package com.ganbaront.wechatlive.feature.intercom.model

data class IntercomMember(
    val id: String,
    val nickname: String,
    val isSpeaking: Boolean,
    val isMe: Boolean
)