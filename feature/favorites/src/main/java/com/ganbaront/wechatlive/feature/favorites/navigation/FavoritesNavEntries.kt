package com.ganbaront.wechatlive.feature.favorites.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.ganbaront.wechatlive.core.navigation.ScreenRoute
import com.ganbaront.wechatlive.feature.favorites.ui.FavoriteEditorScreen
import com.ganbaront.wechatlive.feature.favorites.ui.FavoritesScreen

fun EntryProviderScope<NavKey>.favoritesNavEntries(
    backStack: NavBackStack<NavKey>,
    onBack: () -> Unit
) {
    entry<ScreenRoute.Favorites> {
        FavoritesScreen(
            targetChatId = it.targetChatId,
            onBack = onBack,
            onCreate = { backStack.add(ScreenRoute.FavoriteEditor()) },
            onOpen = { id -> backStack.add(ScreenRoute.FavoriteEditor(id)) }
        )
    }
    entry<ScreenRoute.FavoriteEditor> {
        FavoriteEditorScreen(it.favoriteId, onBack)
    }
}
