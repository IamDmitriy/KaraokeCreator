package com.easyapps.currencyConverter.ui.ratesSearchBar

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SearchBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.easyapps.currencyConverter.core.di.koinViewModel
import com.easyapps.currencyConverter.core.ui.list.BaseLazyColumn
import com.easyapps.currencyConverter.core.ui.textField.InputUIState
import com.easyapps.currencyConverter.ui.main.components.NavigationButton
import com.easyapps.currencyConverter.ui.theme.SpaceNormal
import currencyconverter.composeapp.generated.resources.Res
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

    /*    CenterAlignedTopAppBar(

        )

        SearchBar(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = SpaceNormal),
            query = searchInputUIState.value,
            onQueryChange = listener::onSearchQueryChanged,
            active = false,
            leadingIcon = {
                NavigationButton(
                    onClicked = onOpenMenuClicked
                )
            },
            trailingIcon = {
                Icon(
                    painter = painterResource(Res.drawable.ic_search),
                    // TODO - может быть стоит пройтись и прописать иконки для слабовидящих?
                    contentDescription = null
                )
            },
            onActiveChange = {},
            onSearch = {
                // тригре поиска, но тк он в рил тайме - просто скрывам
            },
            content = {
                BaseLazyColumn(
                    items = uiState.historyItems
                )
            }
        )*/
    CenterAlignedTopAppBar(
        colors = TopAppBarColors(
            containerColor = Color.Transparent,
            scrolledContainerColor = Color.Transparent,
            navigationIconContentColor = Color.Transparent,
            titleContentColor = Color.Transparent,
            actionIconContentColor = Color.Transparent
        ),
        title = {
            SearchBar(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = SpaceNormal),
                query = searchInputUIState.value,
                onQueryChange = listener::onSearchQueryChanged,
                active = false,
                leadingIcon = {
                    NavigationButton(
                        onClicked = onOpenMenuClicked
                    )
                },
                trailingIcon = {
                    Icon(
                        painter = painterResource(Res.drawable.ic_search),
                        // TODO - может быть стоит пройтись и прописать иконки для слабовидящих?
                        contentDescription = null
                    )
                },
                onActiveChange = {},
                onSearch = {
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

