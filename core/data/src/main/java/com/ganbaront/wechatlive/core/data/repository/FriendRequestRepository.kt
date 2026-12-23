package com.ganbaront.wechatlive.core.data.repository

import kotlinx.coroutines.flow.Flow
import com.ganbaront.wechatlive.core.data.model.FriendEvent
import com.ganbaront.wechatlive.core.data.model.FriendProtocol
import com.ganbaront.wechatlive.core.model.Contact
import com.ganbaront.wechatlive.core.model.FriendRequest

interface FriendRequestRepository {
    val friendEvents: Flow<FriendEvent>
    fun observeAllRequests(): Flow<List<FriendRequest>>
    fun getPendingCount(): Flow<Int>
    fun observeUnreadCount(): Flow<Int>
    suspend fun markAllIncomingAsRead()
    suspend fun checkAndMarkExpired(expireDays: Int = 3)
    suspend fun deleteRequest(requestId: String)
    suspend fun sendFriendRequest(
        targetContact: Contact,
        greeting: String,
        remark: String? = null,
        note: String? = null
    ): Result<Unit>
    suspend fun acceptFriendRequest(
        requestId: String,
        remark: String? = null,
        note: String? = null
    ): Result<Unit>
    suspend fun handleIncomingRequest(
        request: FriendProtocol.FriendRequest,
        avatarData: ByteArray?
    ): Result<Unit>
    suspend fun handleRequestResponse(response: FriendProtocol.FriendResponse): Result<Unit>
}
