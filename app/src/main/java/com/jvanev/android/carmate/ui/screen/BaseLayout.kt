package com.jvanev.android.carmate.ui.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.jvanev.android.carmate.R
import com.jvanev.android.carmate.ui.navigation.NavigationDestination
import com.jvanev.android.carmate.ui.navigation.buildNavGraph
import com.jvanev.android.carmate.ui.theme.CarMateTheme
import com.jvanev.android.carmate.ui.theme.Dimens
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map

private val TopBarShape = RoundedCornerShape(bottomStart = Dimens.CornerRounding.layout)

private val BottomBarShape = RoundedCornerShape(topStart = Dimens.CornerRounding.layout)

private val ContentContainerShape = RoundedCornerShape(
    topEnd = Dimens.CornerRounding.layout,
    bottomEnd = Dimens.CornerRounding.layout,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BaseLayout() {
    val focusManager = LocalFocusManager.current
    val snackbarHostState = remember { SnackbarHostState() }
    val navController = rememberNavController()
    val startDestination = NavigationDestination.FINES
    val currentDestination by navController.currentBackStackEntryFlow
        .map { entry ->
            NavigationDestination.destinations[entry.destination.route]
        }
        .filterNotNull()
        .collectAsState(startDestination)

    Scaffold(
        modifier = Modifier.clickable(
            interactionSource = null,
            indication = null,
            onClick = focusManager::clearFocus,
        ),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(text = stringResource(currentDestination.contentDescription))
                },
                modifier = Modifier.clip(shape = TopBarShape),
                navigationIcon = {
                    AnimatedVisibility(
                        visible = currentDestination.backNavigationEnabled,
                        enter = fadeIn() + slideInHorizontally(),
                        exit = slideOutHorizontally() + fadeOut(),
                    ) {
                        IconButton(onClick = navController::navigateUp) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                                contentDescription = stringResource(R.string.navigation_back),
                            )
                        }
                    }
                },
                actions = {
                    val destination = NavigationDestination.SETTINGS

                    IconButton(
                        onClick = {
                            navController.navigate(route = destination.route)
                        },
                        enabled = destination != currentDestination,
                    ) {
                        Icon(
                            painter = painterResource(destination.icon),
                            contentDescription = stringResource(destination.contentDescription),
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary,
                ),
            )
        },
        bottomBar = {
            var cornerColor = MaterialTheme.colorScheme.surfaceContainerLowest

            NavigationBar(
                modifier = Modifier
                    .drawBehind {
                        drawRect(color = cornerColor)
                    }
                    .clip(shape = BottomBarShape),
                containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
            ) {
                NavigationDestination.entries
                    .filter(NavigationDestination::attachedToBottomBar)
                    .forEach { destination ->
                        NavigationBarItem(
                            selected = destination == currentDestination,
                            onClick = {
                                navController.navigate(route = destination.route) {
                                    launchSingleTop = true

                                    popUpTo(navController.graph.id) {
                                        inclusive = true
                                    }
                                }
                            },
                            icon = {
                                Icon(
                                    painter = painterResource(destination.icon),
                                    contentDescription = stringResource(
                                        destination.contentDescription
                                    ),
                                )
                            },
                            label = {
                                Text(text = stringResource(destination.label))
                            },
                        )
                    }
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
    ) { contentPadding ->
        val backgroundColor = Brush.verticalGradient(
            listOf(
                MaterialTheme.colorScheme.surfaceContainerHighest,
                MaterialTheme.colorScheme.surfaceContainerLowest,
            ),
        )
        val cornerColor = MaterialTheme.colorScheme.primary

        NavHost(
            navController = navController,
            startDestination = startDestination.route,
            modifier = Modifier
                .padding(paddingValues = contentPadding)
                .drawBehind {
                    drawRect(
                        color = cornerColor,
                        // Tall enough to cover the area behind the top right rounded corner
                        size = size.copy(height = Dimens.CornerRounding.layout.toPx()),
                    )
                }
                .background(brush = backgroundColor, shape = ContentContainerShape)
                .fillMaxSize(),
            builder = { buildNavGraph(snackbarHostState) },
        )
    }
}

@Preview
@Composable
private fun BaseLayoutPreview() {
    CarMateTheme {
        BaseLayout()
    }
}
