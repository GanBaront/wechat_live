package com.ganbaront.wechatlive.core.media.repository

import com.ganbaront.wechatlive.core.media.model.MediaItem
import com.ganbaront.wechatlive.core.media.model.MediaType

interface LocalMediaRepository {
    suspend fun loadMediaList(types: Array<MediaType>): List<MediaItem>
}
