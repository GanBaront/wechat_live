package com.ganbaront.wechatlive.core.database

import androidx.room3.ColumnTypeConverter
import com.ganbaront.wechatlive.core.model.ContactAddSource
import com.ganbaront.wechatlive.core.model.FriendRequestStatus
import com.ganbaront.wechatlive.core.model.Gender
import com.ganbaront.wechatlive.core.model.MessageType
import com.ganbaront.wechatlive.core.model.SendError
import com.ganbaront.wechatlive.core.model.SendStatus

class DatabaseConverters {

    @ColumnTypeConverter
    fun fromRequestStatus(value: FriendRequestStatus): String = value.name

    @ColumnTypeConverter
    fun toRequestStatus(value: String): FriendRequestStatus = FriendRequestStatus.valueOf(value)

    @ColumnTypeConverter
    fun fromGender(value: Gender): String = value.name

    @ColumnTypeConverter
    fun toGender(value: String): Gender = Gender.valueOf(value)

    @ColumnTypeConverter
    fun fromAddSource(value: ContactAddSource) = value.name

    @ColumnTypeConverter
    fun toAddSource(value: String): ContactAddSource = ContactAddSource.valueOf(value)

    @ColumnTypeConverter
    fun fromMessageType(value: MessageType) = value.name

    @ColumnTypeConverter
    fun toMessageType(value: String): MessageType = MessageType.valueOf(value)

    @ColumnTypeConverter
    fun fromSendStatus(value: SendStatus) = value.name

    @ColumnTypeConverter
    fun toSendStatus(value: String): SendStatus = SendStatus.valueOf(value)

    @ColumnTypeConverter
    fun fromSendError(value: SendError) = value.name

    @ColumnTypeConverter
    fun toSendError(value: String): SendError = SendError.valueOf(value)
}