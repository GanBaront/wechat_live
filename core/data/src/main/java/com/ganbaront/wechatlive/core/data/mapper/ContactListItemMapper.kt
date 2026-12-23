package com.ganbaront.wechatlive.core.data.mapper

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.ganbaront.wechatlive.core.model.Contact
import com.ganbaront.wechatlive.core.model.ContactItem
import com.ganbaront.wechatlive.core.util.getInitial

/** Shared presentation-neutral mapping for contact selection and settings lists. */
fun Contact.toListItem(): ContactItem = ContactItem(
    id = id,
    displayName = displayName,
    nickname = nickname,
    note = note,
    avatarPath = avatarPath,
    isSelf = isSelf,
    initial = displayName.getInitial()
)

@JvmName("toContactListItems")
suspend fun List<Contact>.toListItem(): List<ContactItem> = withContext(Dispatchers.Default) {
    map { it.toListItem() }
}
