package com.easyapps.currencyConverter.ui.main

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.style.TextOverflow
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.easyapps.currencyConverter.core.common.textWrapper.toTextWrapper
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.core.di.koinViewModel
import com.easyapps.currencyConverter.core.ui.cmd.Cmd
import com.easyapps.currencyConverter.core.ui.cmd.ShareTextCmd
import com.easyapps.currencyConverter.core.ui.list.BaseLazyColumn
import com.easyapps.currencyConverter.core.ui.systemUI.SystemUIState
import com.easyapps.currencyConverter.model.THEME_DEBUG_TAG
import com.easyapps.currencyConverter.ui.main.components.MainGraph
import com.easyapps.currencyConverter.ui.theme.SpaceSmall
import com.easyapps.currencyConverter.ui.theme.theme.CustomTheme
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.ic_menu
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

@Composable
fun MainScreen(
    onSystemUIStateChanged: (systemUIState: SystemUIState) -> Unit
) {

    val viewModel: MainViewModel = koinViewModel()

    val navController = rememberNavController()
    val coroutineScope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val navBackStackEntry by navController.currentBackStackEntryAsState()

    LaunchedEffect(navBackStackEntry) {
        navBackStackEntry?.destination?.route?.let {
            viewModel.onRouteSelected(route = it)
        }
    }

    var cmd: Cmd? by remember {
        mutableStateOf(value = null)
    }

    if (cmd != null) {
        val c = cmd
        cmd = null
        c?.execute()
    }

    LaunchedEffect(Unit) {
        viewModel.eventFlow.collect { event ->
            when (event) {
                is MainScreenEvent.OnNavigate -> {
                    navController.navigate(event.route)
                    drawerState.close()
                }

                is MainScreenEvent.ShareText -> {
                    cmd = ShareTextCmd(event.text.toTextWrapper())
                }
            }
        }
    }

    MainScreenContent(
        onSystemUIStateChanged = onSystemUIStateChanged,
        listener = viewModel,
        uiState = viewModel.uiStateFlow.collectAsState().value,
        navController = navController,
        drawerState = drawerState,
        onOpenMenuClicked = {
            coroutineScope.launch {
                drawerState.open()
            }
        }
    )

}

@OptIn(ExperimentalResourceApi::class, ExperimentalMaterial3Api::class)
@Composable
fun MainScreenContent(
    uiState: MainUIState,
    listener: MainListener,
    drawerState: DrawerState,
    navController: NavHostController,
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
        val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())

        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .nestedScroll(scrollBehavior.nestedScrollConnection),
            containerColor = MaterialTheme.colorScheme.background,
            topBar = {
                val backStackEntry by navController.currentBackStackEntryAsState()
                val destination = derivedStateOf {
                    destinations.find {
                        it.route == backStackEntry?.destination?.route
                    } ?: defaultDestination
                }

                AnimatedContent(
                    targetState = destination
                ) {

                }
            }
        ) { paddingValues ->
            MainGraph(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues = paddingValues)
                    .background(color = MaterialTheme.colorScheme.background),
                navController = navController
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalResourceApi::class)
@Composable
fun DefaultMainToolbar(
    text: String,
    onOpenMenuClicked: () -> Unit,
    scrollBehavior: TopAppBarScrollBehavior
) {
    CenterAlignedTopAppBar(
        modifier = Modifier
            .fillMaxWidth(),
        title = {
            AnimatedContent(
                targetState = text
            ) {
                Text(
                    text = "test",
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        },
        navigationIcon = {
            IconButton(
                onClick = onOpenMenuClicked
            ) {
                Icon(
                    painter = painterResource(resource = Res.drawable.ic_menu),
                    contentDescription = null
                )
            }
        },
        scrollBehavior = scrollBehavior
    )
}

