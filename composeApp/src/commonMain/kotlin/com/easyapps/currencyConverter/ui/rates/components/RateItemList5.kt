package com.easyapps.currencyConverter.ui.rates.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.DisposableEffectResult
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.model.REORDER_DEBUG_TAG
import com.easyapps.currencyConverter.ui.rates.models.BaseListItem
import com.easyapps.currencyConverter.ui.rates.models.HeaderItemUiState
import com.easyapps.currencyConverter.ui.rates.models.RateItemUiState
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.ReorderableItem
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.rememberReorderableLazyListState
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.reorderable
import com.easyapps.currencyConverter.ui.theme.SpaceSmall

@Composable
fun RateItemList5(
    modifier: Modifier = Modifier,
    items: List<BaseListItem>,
    onItemClicked: (item: RateItemUiState) -> Unit = {},
    onItemSwiped: (item: RateItemUiState) -> Unit = {},
    // TODO delete it
    onItemReordered: (item: RateItemUiState, insteadOf: RateItemUiState) -> Unit = { item, insteadOf -> },
    onItemReordered2: (startIndex: Int, endIndex: Int) -> Unit = { startIndex, endIndex -> }
) {

    fun getItems() = items

    SideEffect {
        log("SideEffect", REORDER_DEBUG_TAG)
    }

    DisposableEffect(Unit) {
        object : DisposableEffectResult {
            override fun dispose() {
                log("dispose", REORDER_DEBUG_TAG)
            }

        }
    }

    LaunchedEffect(Unit) {
        log("first composition", REORDER_DEBUG_TAG)
    }

    var innerItems by remember {
        mutableStateOf(items.toList())
    }

    LaunchedEffect(items) {
        log("LaunchedEffect items.hashCode() = ${items.hashCode()}", REORDER_DEBUG_TAG)
        innerItems = items.toList()
    }

    log(
        message = """
        items.hashCode = ${items.hashCode()}
        items = $items
        innerItems.hashCode = ${innerItems.hashCode()}
        innerItems = $innerItems
        """.trimIndent(), REORDER_DEBUG_TAG
    )

    val rememberReorderableLazyListState = rememberReorderableLazyListState(
        onMove = { from, to ->
            log(
                message = """
                    onMove to = $to from = $from
                    innerItems hash code = ${innerItems.hashCode()}
                """.trimIndent(),
                REORDER_DEBUG_TAG
            )
            innerItems = innerItems.toMutableList().apply {
                add(to.index, removeAt(from.index))
            }.toList()
        },
        canDragOver = { draggedOver, dragging ->
            val item = innerItems.getOrNull(draggedOver.index) as? RateItemUiState
            val result = item?.isPinned == true
            /*            log(
                            message = """
                            draggedOver = $draggedOver
                            dragging = $dragging
                            item = $item
                            result = $result
                            innerItems.hashCode = ${innerItems.hashCode()}
                        """.trimIndent(),
                            REORDER_DEBUG_TAG
                        )*/
            result
        },
        onDragEnd = { startIndex, endIndex ->
            if (startIndex == endIndex) {
                log("onDragEnd startIndex == endIndex сортировка не изменилась", REORDER_DEBUG_TAG)
            }
            val item = innerItems.getOrNull(startIndex) as? RateItemUiState
                ?: return@rememberReorderableLazyListState
            val insteadOfItem = innerItems.getOrNull(endIndex) as? RateItemUiState
                ?: return@rememberReorderableLazyListState
            log(
                """
                onDragEnd
                startIndex = $startIndex
                endIndex = $endIndex
                item = $item
                insteadOfItem = $insteadOfItem
                items hash code = ${getItems().hashCode()}
                innerItems hash code = ${innerItems.hashCode()}
            """.trimIndent(),
                REORDER_DEBUG_TAG
            )
            //onItemReordered(item, insteadOfItem)
            // Пришлось костылить через viewModel,
            // потому что тут неакутальный список
            onItemReordered2(startIndex, endIndex)
        }
    )

    LazyColumn(
        modifier = modifier
            .reorderable(rememberReorderableLazyListState),
        state = rememberReorderableLazyListState.listState,
        verticalArrangement = Arrangement.spacedBy(space = SpaceSmall),
        contentPadding = PaddingValues(all = SpaceSmall)
    ) {
        items(
            items = innerItems,
            key = { it.id },
            contentType = { it.contentType }
        ) { item ->
            ReorderableItem(
                reorderableState = rememberReorderableLazyListState,
                key = item.id,
            ) { isDragging ->
                when (item) {
                    is RateItemUiState -> {
                        RateItem4(
                            uiState = item,
                            onClicked = { onItemClicked(it) },
                            onSwiped = { onItemSwiped(it) },
                            isDragging = isDragging,
                            reorderableLazyListState = rememberReorderableLazyListState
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
}