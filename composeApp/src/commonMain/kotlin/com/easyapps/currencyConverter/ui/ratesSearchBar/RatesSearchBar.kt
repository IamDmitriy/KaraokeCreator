package com.easyapps.currencyConverter.ui.ratesSearchBar

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.SearchBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.core.di.koinViewModel
import com.easyapps.currencyConverter.core.ui.list.BaseLazyColumn
import com.easyapps.currencyConverter.core.ui.textField.InputUIState
import com.easyapps.currencyConverter.model.TOOLBAR_DEBUG_TAG
import com.easyapps.currencyConverter.ui.main.components.NavigationButton
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.ic_cancel
import currencyconverter.composeapp.generated.resources.ic_search
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RatesSearchBar(
    scrollBehavior: TopAppBarScrollBehavior,
    onOpenMenuClicked: () -> Unit
) {
    val searchBarViewModel: RatesSearchBarViewModel = koinViewModel()

    RatesSearchBarContent(
        uiState = searchBarViewModel.uiStateFlow.collectAsState().value,
        listener = searchBarViewModel,
        searchInputUIStateState = searchBarViewModel.searchInputUIState,
        onOpenMenuClicked = onOpenMenuClicked,
        scrollBehavior = scrollBehavior
    )

}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalResourceApi::class)
@Composable
fun RatesSearchBarContent(
    uiState: RatesSearchBarUIState,
    listener: RatesSearchBarListener,
    searchInputUIStateState: State<InputUIState>,
    onOpenMenuClicked: () -> Unit,
    scrollBehavior: TopAppBarScrollBehavior
) {
    val searchInputUIState = searchInputUIStateState.value

    CenterAlignedTopAppBar(
        colors = TopAppBarColors(
            containerColor = Color.Transparent,
            scrolledContainerColor = Color.Transparent,
            navigationIconContentColor = Color.Transparent,
            titleContentColor = Color.Transparent,
            actionIconContentColor = Color.Transparent
        ),
        title = {
            var isFocused: Boolean by remember {
                mutableStateOf(false)
            }
            val focusRequester = remember { FocusRequester() }

            val focusManager = LocalFocusManager.current
            SearchBar(
                modifier = Modifier
                    .fillMaxWidth()
                    .onFocusChanged {
                        isFocused = it.isFocused
                    }
                    .focusRequester(focusRequester = focusRequester),
                query = searchInputUIState.value,
                onQueryChange = listener::onSearchQueryChanged,
                active = false,
                leadingIcon = {
                    NavigationButton(
                        onClicked = onOpenMenuClicked
                    )
                },
                trailingIcon = {
                    Row(
                        modifier = Modifier,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AnimatedVisibility(
                            enter = fadeIn(),
                            exit = fadeOut(),
                            visible = searchInputUIState.value.isNotEmpty() && isFocused
                        ) {
                            IconButton(
                                onClick = {
                                    listener.onSearchQueryChanged(value = "")
                                }
                            ) {
                                Icon(
                                    painter = painterResource(Res.drawable.ic_cancel),
                                    contentDescription = ""
                                )
                            }
                        }

                        IconButton(
                            onClick = {
                                if (isFocused) {
                                    focusManager.clearFocus()
                                } else {
                                    focusRequester.requestFocus()
                                }
                            }
                        ) {
                            Icon(
                                painter = painterResource(Res.drawable.ic_search),
                                // TODO - может быть стоит пройтись и прописать иконки для слабовидящих?
                                contentDescription = null
                            )
                        }
                    }
                },
                onActiveChange = {},
                onSearch = {
                    log("onSearch triggered", TOOLBAR_DEBUG_TAG)
                    focusManager.clearFocus()
                    // тригре поиска, но тк он в рил тайме - просто скрывам
                },
                content = {
                    BaseLazyColumn(
                        items = uiState.historyItems
                    )
                }
            )
        },
        scrollBehavior = scrollBehavior
    )


}

