package com.jvanev.android.carmate.ui.navigation

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.jvanev.android.carmate.ui.component.ScrollableBox
import com.jvanev.android.carmate.ui.screen.fines.FinesScreen
import com.jvanev.android.carmate.ui.screen.inspection.InspectionScreen
import com.jvanev.android.carmate.ui.screen.insurance.InsuranceScreen
import com.jvanev.android.carmate.ui.screen.settings.SettingsScreen
import com.jvanev.android.carmate.ui.screen.vignette.VignetteScreen

fun NavGraphBuilder.buildNavGraph(snackbarHostState: SnackbarHostState) {
    NavigationDestination.entries.forEach { destination ->
        when (destination) {
            NavigationDestination.FINES -> composable(destination.route) {
                FinesScreen(
                    viewModel = hiltViewModel(),
                    snackbarHostState = snackbarHostState,
                )
            }

            NavigationDestination.INSURANCE -> boxedComposable(destination.route) {
                InsuranceScreen(
                    viewModel = hiltViewModel(),
                    snackbarHostState = snackbarHostState,
                )
            }

            NavigationDestination.INSPECTION -> boxedComposable(destination.route) {
                InspectionScreen(
                    viewModel = hiltViewModel(),
                    snackbarHostState = snackbarHostState,
                )
            }

            NavigationDestination.VIGNETTE -> boxedComposable(destination.route) {
                VignetteScreen(
                    viewModel = hiltViewModel(),
                    snackbarHostState = snackbarHostState,
                )
            }

            NavigationDestination.SETTINGS -> boxedComposable(destination.route) {
                SettingsScreen(viewModel = hiltViewModel())
            }
        }
    }
}

@Suppress("NOTHING_TO_INLINE")
private inline fun NavGraphBuilder.boxedComposable(
    route: String,
    crossinline content: @Composable BoxScope.() -> Unit,
) {
    composable(route = route) {
        ScrollableBox(content = content)
    }
}
