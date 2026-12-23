package com.ganbaront.wechatlive.core.network.connection

import com.ganbaront.wechatlive.core.model.SendError

/**
 * 连接异常类
 */
class ConnectionException(
    message: String,
    val failReason: SendError
) : Exception(message)