package com.jvanev.android.carmate.ui.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.jvanev.android.carmate.R

enum class NavigationDestination(
    val route: String,
    val attachedToBottomBar: Boolean,
    val backNavigationEnabled: Boolean,
    @param:StringRes
    val label: Int,
    @param:DrawableRes
    val icon: Int,
    @param:StringRes
    val contentDescription: Int,
) {
    FINES(
        route = "fines",
        attachedToBottomBar = true,
        backNavigationEnabled = false,
        label = R.string.menu_fines,
        icon = R.drawable.local_police,
        contentDescription = R.string.menu_fines_description,
    ),

    INSURANCE(
        route = "insurance",
        attachedToBottomBar = true,
        backNavigationEnabled = false,
        label = R.string.menu_insurance,
        icon = R.drawable.search_hands_free,
        contentDescription = R.string.menu_insurance_description,
    ),

    INSPECTION(
        route = "inspection",
        attachedToBottomBar = true,
        backNavigationEnabled = false,
        label = R.string.menu_inspection,
        icon = R.drawable.car_repair,
        contentDescription = R.string.menu_inspection_description,
    ),

    VIGNETTE(
        route = "vignette",
        attachedToBottomBar = true,
        backNavigationEnabled = false,
        label = R.string.menu_vignette,
        icon = R.drawable.flyover,
        contentDescription = R.string.menu_vignette_description,
    ),

    SETTINGS(
        route = "settings",
        attachedToBottomBar = false,
        backNavigationEnabled = true,
        label = R.string.navigation_settings,
        icon = R.drawable.settings,
        contentDescription = R.string.navigation_settings,
    );

    companion object {
        val destinations = entries.associateBy { destination ->
            destination.route
        }
    }
}
