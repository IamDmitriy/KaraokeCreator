package com.easyapps.currencyConverter.ui.rates.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.easyapps.currencyConverter.ui.rates.models.BaseListItem
import com.easyapps.currencyConverter.ui.rates.models.HeaderItemUiState
import com.easyapps.currencyConverter.ui.rates.models.RateItemUiState
import com.easyapps.currencyConverter.ui.theme.SpaceSmall

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun RateItemList(
    modifier: Modifier = Modifier,
    items: List<BaseListItem>,
    onItemClicked: (item: RateItemUiState) -> Unit = {},
    onItemSwiped: (item: RateItemUiState) -> Unit = {},
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(space = SpaceSmall),
        contentPadding = PaddingValues(all = SpaceSmall)
    ) {
        items(
            items = items,
            key = { it.id },
            contentType = { it.contentType }
        ) { item ->
            when (item) {
                is RateItemUiState -> {
                    RateItem(
                        modifier = Modifier.animateItemPlacement(),
                        uiState = item,
                        onClicked = { onItemClicked(it) },
                        onSwiped = { onItemSwiped(it) }
                    )
                }

                is HeaderItemUiState -> {
                    HeaderItem(uiState = item)
                }
            }

        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun RateItemList2(
    modifier: Modifier = Modifier,
    items: List<BaseListItem>,
    onItemClicked: (item: RateItemUiState) -> Unit = {},
    onItemSwiped: (item: RateItemUiState) -> Unit = {},
) {

    var offsetY by remember { mutableStateOf(0f) }
    var draggableItem by remember { mutableStateOf<RateItemUiState?>(null) }
    // Начинаем отслеживать движение

    val draggableState = rememberDraggableState { delta ->
        println("rememberDraggableState = $delta")
        offsetY += delta
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .let {
                if (draggableItem == null) {
                    it
                } else {
                    it.draggable(
                        state = draggableState,
                        orientation = Orientation.Vertical,
                        onDragStopped = {
                            println("onDragStopped = $it")
                            draggableItem = null
                            offsetY = 0f
                        }
                    )
                }
            },
        verticalArrangement = Arrangement.spacedBy(space = SpaceSmall),
        contentPadding = PaddingValues(all = SpaceSmall),
        state = rememberLazyListState()
    ) {
        items(
            items = items,
            key = { it.id },
            contentType = { it.contentType }
        ) { uiState ->
            when (uiState) {
                is RateItemUiState -> {
                    RateItem2(
                        modifier = Modifier.animateItemPlacement(),
                        uiState = uiState,
                        onClicked = { onItemClicked(it) },
                        onSwiped = { onItemSwiped(it) },
                        newOffsetY = { us, newOffsetY ->
                            println("newOffsetY = $newOffsetY")
                            offsetY = newOffsetY
                            draggableItem = us
                        },
                        offsetY = if (uiState.id == draggableItem?.id) {
                            offsetY
                        } else {
                            0f
                        }
                    )
                }

                is HeaderItemUiState -> {
                    HeaderItem(uiState = uiState)
                }
            }

        }
    }
}

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterialApi::class)
@Composable
fun RateItemList3(
    modifier: Modifier = Modifier,
    items: List<BaseListItem>,
    onItemClicked: (item: RateItemUiState) -> Unit = {},
    onItemSwiped: (item: RateItemUiState) -> Unit = {},
) {
    val refreshScope = rememberCoroutineScope()
    // Состояние рефреша
    var refreshing by remember { mutableStateOf(false) }

    // Функция рефреша
    fun refresh() = refreshScope.launch {
        refreshing = true
        delay(1500)
        refreshing = false
    }

    // Состояние рефреша, которму нужна функция, что делать при рефреша
    // а так же состояние индикатор
    val pullRefreshState = rememberPullRefreshState(refreshing, ::refresh)

    Box(
        modifier = modifier
            .fillMaxSize()
            .pullRefresh(pullRefreshState)
    ) {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(space = SpaceSmall),
            contentPadding = PaddingValues(all = SpaceSmall)
        ) {
            items(
                items = items,
                key = { it.id },
                contentType = { it.contentType }
            ) { item ->
                val itemModifier = Modifier.animateItemPlacement()

                when (item) {
                    is RateItemUiState -> {
                        RateItem3(
                            modifier = itemModifier,
                            uiState = item,
                            onClicked = { onItemClicked(it) },
                            onSwiped = { onItemSwiped(it) }
                        )
                    }

                    is HeaderItemUiState -> {
                        HeaderItem(
                            modifier = itemModifier,
                            uiState = item
                        )
                    }
                }
            }
        }

        // Конфигуряция индикатора
        PullRefreshIndicator(
            modifier = Modifier.align(Alignment.TopCenter),
            refreshing = refreshing,
            state = pullRefreshState
        )
    }

}