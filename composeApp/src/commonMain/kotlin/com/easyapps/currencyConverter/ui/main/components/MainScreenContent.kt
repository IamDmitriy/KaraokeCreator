package com.easyapps.currencyConverter.ui.main.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.navigationBars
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.core.ui.list.BaseLazyColumn
import com.easyapps.currencyConverter.core.ui.systemUI.SystemUIState
import com.easyapps.currencyConverter.model.ADS_DEBUG_TAG
import com.easyapps.currencyConverter.model.THEME_DEBUG_TAG
import com.easyapps.currencyConverter.ui.components.SpacerHorizontal
import com.easyapps.currencyConverter.ui.main.MainDestination
import com.easyapps.currencyConverter.ui.main.MainListener
import com.easyapps.currencyConverter.ui.main.MainToolbar
import com.easyapps.currencyConverter.ui.main.MainUIState
import com.easyapps.currencyConverter.ui.main.defaultMainDestination
import com.easyapps.currencyConverter.ui.main.mainDestinations
import com.easyapps.currencyConverter.ui.ratesSearchBar.RatesSearchBar
import com.easyapps.currencyConverter.ui.testYandexAds.YandexStickyBanner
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
            },
        ) { paddingValues ->
            LaunchedEffect(paddingValues) {
                log("paddingValues = $paddingValues", ADS_DEBUG_TAG)
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
            ) {

                var bannerHeightDp: Dp? by remember { mutableStateOf(null) }
                LaunchedEffect(bannerHeightDp) {
                    log("bannerHeightDp = $bannerHeightDp", ADS_DEBUG_TAG)
                }

                val navBarsPadding = WindowInsets.navigationBars.asPaddingValues()
                    .calculateBottomPadding()

                LaunchedEffect(navBarsPadding) {
                    log("navBarsPadding = $navBarsPadding", ADS_DEBUG_TAG)
                }
                // Учитываем отступы навигейшн бара
                // Почему то при WindowInsets.ime при скрытой клаве нижний отсуп не учитываем навигейшн бар
                val bottomPadding = paddingValues.calculateBottomPadding()
                LaunchedEffect(bottomPadding) {
                    log("bottomPadding = $bottomPadding", ADS_DEBUG_TAG)
                }
                val correctedBottomPadding = bottomPadding.takeIf { it > navBarsPadding }
                    ?: navBarsPadding

                LaunchedEffect(correctedBottomPadding) {
                    log("correctedBottomPadding = $correctedBottomPadding", ADS_DEBUG_TAG)
                }

                val modifiedPaddings = PaddingValues(
                    top = paddingValues.calculateTopPadding(),
                    bottom = correctedBottomPadding + (bannerHeightDp ?: 0.dp),
                    start = paddingValues.calculateStartPadding(layoutDirection = LayoutDirection.Ltr),
                    end = paddingValues.calculateEndPadding(layoutDirection = LayoutDirection.Ltr),
                )

                LaunchedEffect(paddingValues) {
                    log("modifiedPaddings = $modifiedPaddings", ADS_DEBUG_TAG)
                }

                MainGraph(
                    modifier = Modifier
                        .fillMaxWidth(),
                    navController = navController,
                    paddingValues = modifiedPaddings
                )

                if (uiState.bannerId != null) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(alignment = Alignment.BottomCenter)
                    ) {

                        val density = LocalDensity.current
                        YandexStickyBanner(
                            modifier = Modifier
                                .onSizeChanged {
                                    bannerHeightDp = with(density) {
                                        it.height.toDp()
                                    }
                                },
                            adUnitId = uiState.bannerId,
                        )

                        // Очень странно что по дефолту падинг навигейшен бара не учитывается
                        SpacerHorizontal(
                            size = correctedBottomPadding
                        )
                    }
                }
            }
        }
    }
}