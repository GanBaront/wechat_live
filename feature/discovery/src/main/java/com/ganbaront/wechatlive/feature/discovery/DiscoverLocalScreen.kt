package com.ganbaront.wechatlive.feature.discovery

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.ganbaront.wechatlive.core.designsystem.components.appbar.topbar.WeTopAppBar
import com.ganbaront.wechatlive.core.designsystem.components.menu.WeMenuListItem
import com.ganbaront.wechatlive.core.designsystem.theme.WeTheme

internal enum class DiscoverPage { CHANNELS, SEARCH, GAMES }

@Composable
internal fun DiscoverLocalScreen(page: DiscoverPage, onBack: () -> Unit) {
    val title = stringResource(when (page) {
        DiscoverPage.CHANNELS -> R.string.discover_menu_channels
        DiscoverPage.SEARCH -> R.string.discover_menu_search
        DiscoverPage.GAMES -> R.string.discover_menu_games
    })
    val channels = listOf(
        stringResource(R.string.discover_channel_one),
        stringResource(R.string.discover_channel_two),
        stringResource(R.string.discover_channel_three)
    )
    val games = listOf(
        stringResource(R.string.discover_game_one),
        stringResource(R.string.discover_game_two),
        stringResource(R.string.discover_game_three)
    )
    var query by rememberSaveable { mutableStateOf("") }
    var preview by rememberSaveable { mutableStateOf<String?>(null) }
    val items = when (page) {
        DiscoverPage.CHANNELS -> channels
        DiscoverPage.GAMES -> games
        DiscoverPage.SEARCH -> (channels + games).filter { it.contains(query.trim(), ignoreCase = true) }
    }
    Column(Modifier.fillMaxSize().background(WeTheme.colorScheme.background)) {
        WeTopAppBar(title = title, onBack = onBack)
        Column(
            Modifier.verticalScroll(rememberScrollState()).padding(top = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(stringResource(R.string.discover_demo_notice), Modifier.padding(horizontal = 16.dp),
                color = WeTheme.colorScheme.textSecondary)
            if (page == DiscoverPage.SEARCH) {
                OutlinedTextField(
                    value = query, onValueChange = { query = it },
                    label = { Text(stringResource(R.string.discover_search_hint)) },
                    singleLine = true, modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
            if (items.isEmpty()) {
                Text(stringResource(R.string.discover_search_empty), Modifier.padding(16.dp),
                    color = WeTheme.colorScheme.textSecondary)
            }
            items.forEach { item ->
                WeMenuListItem(label = item, onClick = { preview = item })
            }
        }
    }
    preview?.let { item ->
        AlertDialog(
            onDismissRequest = { preview = null },
            title = { Text(item) },
            text = { Text(stringResource(R.string.discover_demo_notice)) },
            confirmButton = {
                TextButton(onClick = { preview = null }) { Text(stringResource(R.string.discover_close)) }
            }
        )
    }
}
