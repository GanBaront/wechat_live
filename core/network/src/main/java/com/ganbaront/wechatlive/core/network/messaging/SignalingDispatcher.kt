package com.ganbaront.wechatlive.core.network.messaging

import com.ganbaront.wechatlive.core.data.model.ChatProtocol

/**
 * 信令消息分发接口
 */
interface SignalingDispatcher {
    suspend fun onSignalingReceived(protocol: ChatProtocol.Signaling)
}
