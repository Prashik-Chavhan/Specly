package com.pc.specly.ui.navigation

import androidx.compose.animation.ContentTransform
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavMetadataKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.get
import androidx.navigation3.runtime.metadata
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay

private object TabIndexKey : NavMetadataKey<Int>

private fun tabMetadata(route: BottomRoute) = metadata {
    put(TabIndexKey, bottomBarList.indexOfFirst { it.route == route })
}

private fun tabTransition(
    initialIndex: Int,
    targetIndex: Int,
    isRtl: Boolean
): ContentTransform {
    if (initialIndex == -1 || targetIndex == -1 || initialIndex == targetIndex) {
        return fadeIn(
            animationSpec = tween(durationMillis = 220, easing = FastOutSlowInEasing)
        ) togetherWith fadeOut(
            animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing)
        )
    }

    val baseDirection = if (targetIndex > initialIndex) 1 else -1
    val direction = if (isRtl) -baseDirection else baseDirection

    return (slideInHorizontally(
        animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing),
        initialOffsetX = { fullWidth -> direction * fullWidth / 4 }
    ) + fadeIn(
        animationSpec = tween(durationMillis = 260, easing = FastOutSlowInEasing)
    )) togetherWith (slideOutHorizontally(
        animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing),
        targetOffsetX = { fullWidth -> -direction * fullWidth / 4 }
    ) + fadeOut(
        animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing)
    ))
}

@Composable
fun BottomNavGraph(modifier: Modifier = Modifier) {
    val bottomBackStack = rememberNavBackStack(BottomRoute.Home)
    val currentRoute = bottomBackStack.last() as BottomRoute
    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl

    Scaffold(
        bottomBar = {
            BottomBar(
                selectedRoute = currentRoute,
                onItemClick = { route ->
                    if (currentRoute != route) {
                        bottomBackStack.removeLastOrNull()
                        bottomBackStack.add(route)
                    }
                },
                modifier = Modifier.padding(12.dp)
            )
        },
        modifier = modifier
    ) { paddingValues ->
        NavDisplay(
            modifier = Modifier.padding(paddingValues),
            backStack = bottomBackStack,
            transitionSpec = {
                val initialIndex = initialState.entries.lastOrNull()?.metadata?.get(TabIndexKey) ?: -1
                val targetIndex = targetState.entries.lastOrNull()?.metadata?.get(TabIndexKey) ?: -1
                tabTransition(initialIndex, targetIndex, isRtl)
            },
            popTransitionSpec = {
                val initialIndex = initialState.entries.lastOrNull()?.metadata?.get(TabIndexKey) ?: -1
                val targetIndex = targetState.entries.lastOrNull()?.metadata?.get(TabIndexKey) ?: -1
                tabTransition(initialIndex, targetIndex, isRtl)
            },
            predictivePopTransitionSpec = {
                val initialIndex = initialState.entries.lastOrNull()?.metadata?.get(TabIndexKey) ?: -1
                val targetIndex = targetState.entries.lastOrNull()?.metadata?.get(TabIndexKey) ?: -1
                tabTransition(initialIndex, targetIndex, isRtl)
            },
            entryProvider = entryProvider {
                entry<BottomRoute.Home>(metadata = tabMetadata(BottomRoute.Home)) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Welcome to Home Screen!!!"
                        )
                    }
                }
                entry<BottomRoute.Hardware>(metadata = tabMetadata(BottomRoute.Hardware)) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Welcome to Hardware Screen!!!"
                        )
                    }
                }
                entry<BottomRoute.Battery>(metadata = tabMetadata(BottomRoute.Battery)) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Welcome to Battery Screen!!!"
                        )
                    }
                }
                entry<BottomRoute.Sensor>(metadata = tabMetadata(BottomRoute.Sensor)) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Welcome to Sensor Screen!!!"
                        )
                    }
                }
            }
        )
    }
}