package com.easyapps.currencyConverter.ui.main.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.core.ui.list.BaseLazyColumn
import com.easyapps.currencyConverter.core.ui.systemUI.SystemUIState
import com.easyapps.currencyConverter.model.THEME_DEBUG_TAG
import com.easyapps.currencyConverter.ui.main.MainDestination
import com.easyapps.currencyConverter.ui.main.MainListener
import com.easyapps.currencyConverter.ui.main.MainToolbar
import com.easyapps.currencyConverter.ui.main.MainUIState
import com.easyapps.currencyConverter.ui.main.defaultMainDestination
import com.easyapps.currencyConverter.ui.main.mainDestinations
import com.easyapps.currencyConverter.ui.ratesSearchBar.RatesSearchBar
import com.easyapps.currencyConverter.ui.theme.SpaceSmall
import com.easyapps.currencyConverter.ui.theme.theme.CustomTheme
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalMaterial3Api::class, ExperimentalResourceApi::class)
@Composable
fun MainScreenContent(
    uiState: MainUIState,
    listener: MainListener,
    drawerState: DrawerState,
    navController: NavHostController,
    navBackStackEntry: NavBackStackEntry?,
    onOpenMenuClicked: () -> Unit,
    onSystemUIStateChanged: (systemUIState: SystemUIState) -> Unit
) {

    val isLightContent = CustomTheme.colors.isDark
    LaunchedEffect(isLightContent) {
        log("MainScreenContent isLightContent = $isLightContent", THEME_DEBUG_TAG)
        onSystemUIStateChanged(
            SystemUIState(
                isLightContent = isLightContent
            )
        )
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                BaseLazyColumn(
                    modifier = Modifier
                        .padding(horizontal = SpaceSmall),
                    items = uiState.menuItems,
                    callback = listener
                )
            }
        }
    ) {
        val destination: MainDestination by derivedStateOf {
            mainDestinations.find {
                it.route == navBackStackEntry?.destination?.route
            } ?: defaultMainDestination
        }

        val mainToolBar = destination.mainToolBar
        val mainToolbarType = mainToolBar.type

        val topAppBarState = when (mainToolbarType) {
            MainToolbar.Type.DEFAULT -> rememberTopAppBarState()

            MainToolbar.Type.RATES_SEARCH_BAR -> rememberTopAppBarState()
        }

        val scrollBehavior = when (mainToolbarType) {
            MainToolbar.Type.DEFAULT -> TopAppBarDefaults.pinnedScrollBehavior(
                topAppBarState
            )

            MainToolbar.Type.RATES_SEARCH_BAR -> TopAppBarDefaults.enterAlwaysScrollBehavior(
                topAppBarState
            )
        }

        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .nestedScroll(scrollBehavior.nestedScrollConnection),
            contentWindowInsets = WindowInsets.ime,
            containerColor = MaterialTheme.colorScheme.background,
            topBar = {
                AnimatedContent(
                    targetState = mainToolBar.type,
                    transitionSpec = { fadeIn() togetherWith fadeOut() }
                ) {
                    when (mainToolBar.type) {
                        MainToolbar.Type.DEFAULT -> DefaultMainToolbar(
                            text = mainToolBar.title?.let { stringResource(it) } ?: "",
                            onOpenMenuClicked = onOpenMenuClicked,
                            scrollBehavior = scrollBehavior
                        )

                        MainToolbar.Type.RATES_SEARCH_BAR -> RatesSearchBar(
                            onOpenMenuClicked = onOpenMenuClicked,
                            scrollBehavior = scrollBehavior
                        )
                    }

                }
            }
        ) { paddingValues ->
            MainGraph(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = MaterialTheme.colorScheme.background),
                navController = navController,
                paddingValues = paddingValues
            )
        }
    }
}