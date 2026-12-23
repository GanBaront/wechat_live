package com.ganbaront.wechatlive.feature.intercom.model

data class IntercomRoomState(
    val channelId: String = "",
    val members: List<IntercomMember> = emptyList()
) {
    val speakers: List<IntercomMember>
        get() = members.filter(IntercomMember::isSpeaking)
}
