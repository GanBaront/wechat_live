package com.ganbaront.wechatlive.core.data.repository

import com.ganbaront.wechatlive.core.model.Contact
import com.ganbaront.wechatlive.core.model.ContactAddSource

interface AddFriendRepository {
    suspend fun handleScannedQRCode(qrContent: String): Result<Contact>
    suspend fun generateMyQRCode(): String
    fun getContactFromCache(contactId: String): Contact?
    suspend fun fetchProfile(userId: String, source: ContactAddSource? = null): Contact?
}
