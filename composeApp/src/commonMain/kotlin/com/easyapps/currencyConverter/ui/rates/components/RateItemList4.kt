package com.easyapps.currencyConverter.ui.rates.components

import androidx.compose.foundation.ExperimentalFoundationApi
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.model.REORDER_DEBUG_TAG
import com.easyapps.currencyConverter.ui.rates.models.BaseListItem
import com.easyapps.currencyConverter.ui.rates.models.HeaderItemUiState
import com.easyapps.currencyConverter.ui.rates.models.RateItemUiState
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.ReorderableItem
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.rememberReorderableLazyListState
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.reorderable
import com.easyapps.currencyConverter.ui.theme.SpaceSmall


// Варик не работал
// Но тут есть прииер пул ту рефреш
@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterialApi::class)
@Composable
fun RateItemList4(
    modifier: Modifier = Modifier,
    items: List<BaseListItem>,
    onItemClicked: (item: RateItemUiState) -> Unit = {},
    onItemSwiped: (item: RateItemUiState) -> Unit = {},
    onItemReordered: (item: RateItemUiState, insteadOf: RateItemUiState) -> Unit = { item, insteadOf -> }
) {
    log(message = "items = $items", tag = REORDER_DEBUG_TAG)
    var areMoving by remember { mutableStateOf(false) }
    log(message = "areMoving = $areMoving", tag = REORDER_DEBUG_TAG)

    var innerItems by remember { mutableStateOf(items) }
    log(message = "innerItems = $items", tag = REORDER_DEBUG_TAG)

    val resultItems = if (areMoving) {
        innerItems
    } else {
        items
    }
    log(message = "resultItems = $items", tag = REORDER_DEBUG_TAG)

    val set = items.mapNotNull {
        val isPinned = (it as? RateItemUiState)?.isPinned ?: false
        if (isPinned) it.id else null
    }.toSet()
    log(message = "set = $set", tag = REORDER_DEBUG_TAG)

    LaunchedEffect(areMoving) {
        if (!areMoving) innerItems = items
    }

    val reorderableLazyListState = rememberReorderableLazyListState(
        onMove = { from, to ->
            areMoving = true
            log("onMove from = $from, to = $to", tag = REORDER_DEBUG_TAG)

            innerItems = innerItems.toMutableList().apply {
                add(to.index, removeAt(from.index))
            }
        },
        onDragEnd = { startIndex, endIndex ->
            log("onDragEnd startIndex = $startIndex, endIndex = $endIndex", tag = REORDER_DEBUG_TAG)
            val item = items[startIndex] as? RateItemUiState
                ?: return@rememberReorderableLazyListState
            val insteadOf = items[endIndex] as? RateItemUiState
                ?: return@rememberReorderableLazyListState

            onItemReordered(item, insteadOf)
            areMoving = false
        },
        listState = rememberLazyListState(),
        canDragOver = { draggedOver, dragging ->
            areMoving = true
            /*   areMoving = true
               set.contains(draggedOver.key).apply {
                   log(
                       message = """
                       canDragOver
                       draggedOver = $draggedOver
                       dragging = $dragging
                       set = $set
                   """.trimIndent(), tag = REORDER_DEBUG_TAG
                   )
               }*/
            true
        }
    )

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
            .pullRefresh(
                state = pullRefreshState,
                enabled = true
            )
    ) {
        LazyColumn(
            state = reorderableLazyListState.listState,
            modifier = modifier
                .fillMaxSize()
                .reorderable(
                    state = reorderableLazyListState
                ),
            verticalArrangement = Arrangement.spacedBy(space = SpaceSmall),
            contentPadding = PaddingValues(all = SpaceSmall)
        ) {
            items(
                items = resultItems,
                key = { it.id },
                contentType = { it.contentType }
            ) { item ->
                val itemModifier = Modifier.animateItemPlacement()
                ReorderableItem(
                    key = item.id,
                    modifier = itemModifier,
                    state = reorderableLazyListState,
                    orientationLocked = true
                ) { isDragging ->
                    when (item) {
                        is RateItemUiState -> {
                            RateItem4(
                                uiState = item,
                                onClicked = { onItemClicked(it) },
                                onSwiped = { onItemSwiped(it) },
                                reorderableLazyListState = reorderableLazyListState,
                                isDragging = isDragging
                            )
                        }

                        is HeaderItemUiState -> {
                            HeaderItem(
                                uiState = item
                            )
                        }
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