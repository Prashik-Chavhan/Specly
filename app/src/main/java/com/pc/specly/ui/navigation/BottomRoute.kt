package com.pc.specly.ui.navigation

import androidx.annotation.DrawableRes
import androidx.navigation3.runtime.NavKey
import com.pc.specly.R
import kotlinx.serialization.Serializable

@Serializable
sealed interface BottomRoute : NavKey {
    @Serializable
    data object Home : BottomRoute, NavKey

    @Serializable
    data object Hardware : BottomRoute, NavKey

    @Serializable
    data object Battery : BottomRoute, NavKey

    @Serializable
    data object Sensor : BottomRoute, NavKey
}

data class BottomNavItem(
    val route: NavKey,
    @DrawableRes val icon: Int,
    val label: String
)

val bottomBarList = listOf(
    BottomNavItem(
        BottomRoute.Home,
        R.drawable.ic_home,
        "Home"
    ),
    BottomNavItem(
        BottomRoute.Hardware,
        R.drawable.ic_hardware,
        "Hardware"
    ),
    BottomNavItem(
        BottomRoute.Battery,
        R.drawable.ic_battery,
        "Battery"
    ),
    BottomNavItem(
        BottomRoute.Sensor,
        R.drawable.ic_sensor,
        "Sensor"
    )
)