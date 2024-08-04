package com.easyapps.currencyConverter.ui.main

import androidx.compose.material3.DrawerValue
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.easyapps.currencyConverter.core.common.textWrapper.toTextWrapper
import com.easyapps.currencyConverter.core.di.koinViewModel
import com.easyapps.currencyConverter.core.ui.cmd.Cmd
import com.easyapps.currencyConverter.core.ui.cmd.ShareTextCmd
import com.easyapps.currencyConverter.core.ui.systemUI.SystemUIState
import com.easyapps.currencyConverter.ui.main.components.MainScreenContent
import kotlinx.coroutines.launch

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
        },
        navBackStackEntry = navBackStackEntry
    )
}