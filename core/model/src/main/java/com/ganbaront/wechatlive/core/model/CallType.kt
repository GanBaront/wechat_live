package com.ganbaront.wechatlive.core.model

/**
 * 通话类型
 */
enum class CallType {
    Voice,
    Video;

    val isVideoCall: Boolean get() = this == Video
}
