package com.easyapps.currencyConverter.ui.rates2.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.model.REORDER_DEBUG_TAG
import com.easyapps.currencyConverter.ui.rates2.components.rateItem.RateItem2
import com.easyapps.currencyConverter.ui.rates2.models.BaseRatesListItem
import com.easyapps.currencyConverter.ui.rates2.models.HeaderItemUIState
import com.easyapps.currencyConverter.ui.rates2.models.RateItemUIState
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.ReorderableItem
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.rememberReorderableLazyListState
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.reorderable
import com.easyapps.currencyConverter.ui.theme.SpaceSmall

@Composable
fun RateItemList2(
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
    items: List<BaseRatesListItem>,
    onItemClicked: (item: RateItemUIState) -> Unit = {},
    onItemSwiped: (item: RateItemUIState) -> Unit = {},
    onItemReordered: (startIndex: Int, endIndex: Int) -> Unit = { _, _ -> }
) {

    fun getItems() = items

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
        canDragOver = { draggedOver, _ ->
            val item = innerItems.getOrNull(draggedOver.index) as? RateItemUIState
            val result = item?.isPinned == true
            result
        },
        onDragEnd = { startIndex, endIndex ->
            if (startIndex == endIndex) {
                log("onDragEnd startIndex == endIndex сортировка не изменилась", REORDER_DEBUG_TAG)
            }
            val item = innerItems.getOrNull(startIndex) as? RateItemUIState
                ?: return@rememberReorderableLazyListState
            val insteadOfItem = innerItems.getOrNull(endIndex) as? RateItemUIState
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
            onItemReordered(startIndex, endIndex)
        }
    )

    LazyColumn(
        modifier = modifier
            .reorderable(rememberReorderableLazyListState),
        state = rememberReorderableLazyListState.listState,
        verticalArrangement = Arrangement.spacedBy(space = SpaceSmall),
        contentPadding = contentPadding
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
                    is RateItemUIState -> {
                        RateItem2(
                            uiState = item,
                            onClicked = { onItemClicked(it) },
                            onSwiped = { onItemSwiped(it) },
                            isDragging = isDragging,
                            reorderableLazyListState = rememberReorderableLazyListState
                        )
                    }

                    is HeaderItemUIState -> {
                        HeaderItem2(
                            uiState = item
                        )
                    }
                }
            }

        }
    }
}