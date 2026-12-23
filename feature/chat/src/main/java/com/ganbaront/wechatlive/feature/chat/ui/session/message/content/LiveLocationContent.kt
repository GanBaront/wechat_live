package com.ganbaront.wechatlive.feature.chat.ui.session.message.content

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.ganbaront.wechatlive.core.data.model.ChatMessage
import com.ganbaront.wechatlive.core.data.model.MessageContent
import com.ganbaront.wechatlive.feature.chat.R
import com.ganbaront.wechatlive.feature.chat.ui.session.LocalChatContext
import com.ganbaront.wechatlive.core.designsystem.R as DesignR

@Composable
fun LiveLocationContent(message: ChatMessage) {
    val content = message.content as MessageContent.LiveLocation
    val active = LocalChatContext.current.activeLiveLocationRoomId == content.roomId

    Row(
        modifier = Modifier
            .width(210.dp)
            .padding(horizontal = 13.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painterResource(DesignR.drawable.ic_location_filled),
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = if (active) Color(0xFF07C160) else Color.Gray
        )
        Text(
            text = if (!active) stringResource(R.string.live_location_ended)
            else if (message.isFromMe) stringResource(R.string.live_location_started_me)
            else stringResource(R.string.live_location_started_peer),
            modifier = Modifier.padding(start = 9.dp),
            color = if (active) Color.Unspecified else Color.Gray
        )
    }
}
