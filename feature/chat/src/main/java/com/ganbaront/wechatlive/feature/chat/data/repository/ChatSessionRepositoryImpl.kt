package com.ganbaront.wechatlive.feature.chat.data.repository

import android.util.LruCache
import androidx.room3.withWriteTransaction
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import com.ganbaront.wechatlive.core.data.repository.ChatSessionRepository
import com.ganbaront.wechatlive.core.data.storage.AssetOwner
import com.ganbaront.wechatlive.core.data.storage.AssetOwnerType
import com.ganbaront.wechatlive.core.data.storage.AssetReferenceManager
import com.ganbaront.wechatlive.core.database.WeDatabase
import com.ganbaront.wechatlive.core.database.dao.ChatSessionDao
import com.ganbaront.wechatlive.core.database.dao.ConnectionInfoDao
import com.ganbaront.wechatlive.core.database.dao.MessageDao
import com.ganbaront.wechatlive.core.model.ChatSession
import com.ganbaront.wechatlive.core.model.MessageType
import com.ganbaront.wechatlive.core.network.messaging.ChunkStorageManager
import com.ganbaront.wechatlive.core.util.getOrPutAsync
import com.ganbaront.wechatlive.feature.chat.data.mapper.toDomain
import com.ganbaront.wechatlive.feature.chat.data.mapper.toEntity
import com.ganbaront.wechatlive.feature.chat.data.store.MusicLibraryStore
import com.ganbaront.wechatlive.feature.chat.data.store.StickerStore
import javax.inject.Inject

class ChatSessionRepositoryImpl @Inject constructor(
    private val database: WeDatabase,
    private val chatSessionDao: ChatSessionDao,
    private val connectionInfoDao: ConnectionInfoDao,
    private val messageDao: MessageDao,
    private val assetReferenceManager: AssetReferenceManager,
    private val chunkStorageManager: ChunkStorageManager,
    private val stickerStore: StickerStore,
    private val musicLibraryStore: MusicLibraryStore
) : ChatSessionRepository {

    // 会话缓存
    private val sessionCache = LruCache<String, ChatSession>(100)

    override fun observeAllSessions(): Flow<List<ChatSession>> {
        return chatSessionDao.observeAll().map { list ->
            list.map { it.toDomain() }
        }
    }

    override fun observeSession(sessionId: String): Flow<ChatSession?> {
        val sessionFlow = chatSessionDao.observeById(sessionId)
        val onlineStatusFlow = connectionInfoDao.observeOnlineStatus(sessionId)

        return sessionFlow.combine(onlineStatusFlow) { entity, isOnline ->
            entity?.toDomain()?.copy(
                isOnline = isOnline ?: false
            )
        }
    }

    override suspend fun getSession(sessionId: String): ChatSession? {
        return sessionCache.getOrPutAsync(sessionId) {
            chatSessionDao.getById(sessionId)?.toDomain()
        }
    }

    override suspend fun isSessionMuted(sessionId: String): Boolean {
        return getSession(sessionId)?.isMuted == true
    }

    override suspend fun exists(sessionId: String): Boolean {
        return getSession(sessionId) != null
    }

    override suspend fun createSession(session: ChatSession) {
        chatSessionDao.insert(session.toEntity())
        sessionCache.remove(session.id)
    }

    override suspend fun markAsRead(sessionId: String) {
        chatSessionDao.update(sessionId) { session ->
            session.copy(unreadCount = 0)
        }
        sessionCache.remove(sessionId)
    }

    override suspend fun markAsUnread(sessionId: String) {
        chatSessionDao.update(sessionId) { session ->
            session.copy(unreadCount = 1)
        }
        sessionCache.remove(sessionId)
    }

    override suspend fun updateDraft(sessionId: String, draft: String?) {
        chatSessionDao.update(sessionId) { session ->
            session.copy(draftMessage = draft)
        }
        sessionCache.remove(sessionId)
    }

    override suspend fun togglePin(sessionId: String, isPinned: Boolean) {
        chatSessionDao.update(sessionId) { session ->
            session.copy(
                isPinned = isPinned,
                isBottomed = if (isPinned) false else session.isBottomed
            )
        }
        sessionCache.remove(sessionId)
    }

    override suspend fun toggleBottom(sessionId: String, isBottomed: Boolean) {
        chatSessionDao.update(sessionId) { session ->
            session.copy(
                isBottomed = isBottomed,
                isPinned = if (isBottomed) false else session.isPinned
            )
        }
        sessionCache.remove(sessionId)
    }

    override suspend fun toggleMute(sessionId: String, isMuted: Boolean) {
        chatSessionDao.update(sessionId) { session ->
            session.copy(isMuted = isMuted)
        }
        sessionCache.remove(sessionId)
    }

    override suspend fun updateBackground(sessionId: String, backgroundPath: String?) {
        chatSessionDao.update(sessionId) { session ->
            session.copy(backgroundPath = backgroundPath)
        }
        sessionCache.remove(sessionId)
    }

    override suspend fun setTemporary(sessionId: String, expiresAt: Long?) {
        chatSessionDao.update(sessionId) { session ->
            session.copy(
                isTemporary = expiresAt != null,
                expiresAt = expiresAt,
                temporaryPeerPublicKey = if (expiresAt == null) null else session.temporaryPeerPublicKey,
                isPinned = expiresAt == null && session.isPinned,
                isBottomed = expiresAt == null && session.isBottomed
            )
        }
        sessionCache.remove(sessionId)
    }

    override suspend fun cleanupExpiredTemporarySessions(now: Long): List<String> {
        val expiredIds = chatSessionDao.getExpiredTemporarySessionIds(now)
        expiredIds.forEach { sessionId ->
            deleteSession(sessionId, shouldHide = true)
        }
        return expiredIds
    }

    override suspend fun hideSession(sessionId: String) {
        chatSessionDao.update(sessionId) { session ->
            session.copy(isHidden = true)
        }
        sessionCache.remove(sessionId)
    }

    override suspend fun deleteSession(sessionId: String, shouldHide: Boolean) {
        val wasTemporary = chatSessionDao.getById(sessionId)?.isTemporary == true
        // 查询当前会话所有的媒体文件，方便统一删除
        val messageIds = messageDao.getIdsBySessionId(sessionId)
        messageDao.getByIds(messageIds.toSet())
            .forEach { preserveLibraryAsset(it.contentType, it.localPath) }
        val transferIds = messageDao.getTransferRelatedIdsBySessionId(sessionId)

        // 删除会话，不真正删除这条记录，目的是保留 置顶/免到扰 等设置
        // 执行：清空消息+隐藏会话
        database.withWriteTransaction {
            chatSessionDao.clearLastMessage(sessionId)
            if (shouldHide) {
                hideSession(sessionId)
                chatSessionDao.update(sessionId) { session ->
                    session.copy(
                        contactAvatar = if (wasTemporary) null else session.contactAvatar,
                        isTemporary = false,
                        expiresAt = null,
                        temporaryPeerPublicKey = null
                    )
                }
            }
            messageDao.deleteBySessionId(sessionId)
        }

        // 清理可能存在的本地文件
        assetReferenceManager.detachAll(AssetOwnerType.Message, messageIds)
        if (shouldHide) {
            assetReferenceManager.detach(AssetOwner(AssetOwnerType.ChatSession, sessionId))
        }

        // 清理可能存在的文件分片
        chunkStorageManager.cleanupBatch(transferIds)

        // 从缓存清除
        sessionCache.remove(sessionId)
    }

    override suspend fun deleteAllSessions() {
        // 查询所有会话的媒体文件路径
        val messageIds = messageDao.getAllIds()
        messageDao.getByIds(messageIds.toSet())
            .forEach { preserveLibraryAsset(it.contentType, it.localPath) }

        // 清空所有消息 + 隐藏所有会话（保留置顶/免打扰等设置）
        database.withWriteTransaction {
            chatSessionDao.clearAll()
            messageDao.deleteAll()
        }

        // 清理可能存在的本地文件
        assetReferenceManager.detachAll(AssetOwnerType.Message, messageIds)

        // 清理可能存在的文件分片
        chunkStorageManager.clearAllTransfers()

        // 清空会话缓存
        sessionCache.evictAll()
    }

    override fun observeTotalUnreadCount(): Flow<Int> {
        return chatSessionDao.observeAll().map { list ->
            list.sumOf {
                // 排除开启了免到扰的
                if (!it.isMuted) {
                    it.unreadCount
                } else {
                    0
                }
            }
        }
    }

    override suspend fun preload() {
        observeAllSessions().firstOrNull()
    }

    private suspend fun preserveLibraryAsset(type: MessageType, path: String?) {
        when (type) {
            MessageType.Sticker -> stickerStore.preserveIfManaged(path)
            MessageType.Music -> musicLibraryStore.preserveIfManaged(path)
            else -> Unit
        }
    }
}
