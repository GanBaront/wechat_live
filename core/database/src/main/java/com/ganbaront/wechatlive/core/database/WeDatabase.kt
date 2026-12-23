package com.ganbaront.wechatlive.core.database

import androidx.room3.ColumnTypeConverters
import androidx.room3.DaoReturnTypeConverters
import androidx.room3.Database
import androidx.room3.RoomDatabase
import androidx.room3.paging.PagingSourceDaoReturnTypeConverter
import com.ganbaront.wechatlive.core.database.dao.ChatSessionDao
import com.ganbaront.wechatlive.core.database.dao.ConnectionInfoDao
import com.ganbaront.wechatlive.core.database.dao.ContactDao
import com.ganbaront.wechatlive.core.database.dao.ContactTagDao
import com.ganbaront.wechatlive.core.database.dao.FavoriteDao
import com.ganbaront.wechatlive.core.database.dao.FriendRequestDao
import com.ganbaront.wechatlive.core.database.dao.MediaAssetReferenceDao
import com.ganbaront.wechatlive.core.database.dao.MediaFileDao
import com.ganbaront.wechatlive.core.database.dao.MessageDao
import com.ganbaront.wechatlive.core.database.entity.ChatSessionEntity
import com.ganbaront.wechatlive.core.database.entity.ConnectionInfoEntity
import com.ganbaront.wechatlive.core.database.entity.ContactEntity
import com.ganbaront.wechatlive.core.database.entity.ContactTagEntity
import com.ganbaront.wechatlive.core.database.entity.ContactTagMemberEntity
import com.ganbaront.wechatlive.core.database.entity.FavoriteEntity
import com.ganbaront.wechatlive.core.database.entity.FriendRequestEntity
import com.ganbaront.wechatlive.core.database.entity.MediaAssetReferenceEntity
import com.ganbaront.wechatlive.core.database.entity.MediaFileEntity
import com.ganbaront.wechatlive.core.database.entity.MessageEntity

@Database(
    entities = [
        FriendRequestEntity::class,
        ContactEntity::class,
        ChatSessionEntity::class,
        MessageEntity::class,
        ConnectionInfoEntity::class,
        MediaFileEntity::class,
        ContactTagEntity::class,
        ContactTagMemberEntity::class,
        MediaAssetReferenceEntity::class,
        FavoriteEntity::class
    ],
    version = 11,
    exportSchema = true
)
@ColumnTypeConverters(DatabaseConverters::class)
@DaoReturnTypeConverters(PagingSourceDaoReturnTypeConverter::class)
abstract class WeDatabase : RoomDatabase() {
    abstract fun friendRequestDao(): FriendRequestDao
    abstract fun contactDao(): ContactDao
    abstract fun chatSessionDao(): ChatSessionDao
    abstract fun messageDao(): MessageDao
    abstract fun connectionInfoDao(): ConnectionInfoDao
    abstract fun mediaFileDao(): MediaFileDao
    abstract fun mediaAssetReferenceDao(): MediaAssetReferenceDao
    abstract fun contactTagDao(): ContactTagDao
    abstract fun favoriteDao(): FavoriteDao
}
