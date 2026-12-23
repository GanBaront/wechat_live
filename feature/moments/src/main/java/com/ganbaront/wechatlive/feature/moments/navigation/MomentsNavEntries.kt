package com.ganbaront.wechatlive.feature.moments.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.ganbaront.wechatlive.core.navigation.ScreenRoute
import com.ganbaront.wechatlive.feature.moments.ui.cover.ChangeMomentCoverScreen
import com.ganbaront.wechatlive.feature.moments.ui.cover.PhotographerWorksScreen
import com.ganbaront.wechatlive.feature.moments.ui.list.MomentsScreen
import com.ganbaront.wechatlive.feature.moments.ui.post.PostMomentRoute

fun EntryProviderScope<NavKey>.momentsNavEntries(
    backStack: NavBackStack<NavKey>,
    onBack: () -> Unit
) {
    entry<ScreenRoute.Moments> {
        MomentsScreen(
            onBack = onBack,
            onPost = { backStack.add(ScreenRoute.PostMoment) },
            onCover = { backStack.add(ScreenRoute.ChangeMomentCover) }
        )
    }
    entry<ScreenRoute.PostMoment> {
        PostMomentRoute(onBack)
    }
    entry<ScreenRoute.ChangeMomentCover> {
        ChangeMomentCoverScreen(
            onBack = onBack,
            onPhotographerWorks = { backStack.add(ScreenRoute.PhotographerCovers) }
        )
    }
    entry<ScreenRoute.PhotographerCovers> {
        PhotographerWorksScreen(
            onBack = onBack,
            onChanged = {
                repeat(2) { onBack() }
            }
        )
    }
}
