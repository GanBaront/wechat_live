package com.ganbaront.wechatlive.feature.contacts.data.mapper

import com.ganbaront.wechatlive.core.database.entity.ContactEntity
import com.ganbaront.wechatlive.core.model.Contact
import com.ganbaront.wechatlive.core.model.ContactRelation

fun ContactEntity.toDomain(): Contact = Contact(
    id = id,
    nickname = nickname,
    avatarPath = avatarPath,
    signature = signature,
    gender = gender,
    remarkName = remarkName,
    note = note,
    relation = ContactRelation.Friend,
    source = source,
    isBlocked = isBlocked,
    isStarred = isStarred,
    isFromMe = isFromMe,
    publicKey = publicKey,
    addedAt = audit.createdAt,
    version = version
)

fun Contact.toEntity(): ContactEntity = ContactEntity(
    id = id,
    nickname = nickname,
    avatarPath = avatarPath,
    signature = signature,
    gender = gender,
    remarkName = remarkName,
    note = note,
    isBlocked = isBlocked,
    isStarred = isStarred,
    source = source,
    isFromMe = isFromMe,
    publicKey = publicKey,
    version = version
)

@JvmName("toContactDomainList")
fun List<ContactEntity>.toDomain(): List<Contact> = map { it.toDomain() }

