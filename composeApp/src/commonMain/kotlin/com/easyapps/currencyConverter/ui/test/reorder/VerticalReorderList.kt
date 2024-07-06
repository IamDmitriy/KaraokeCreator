package com.easyapps.currencyConverter.ui.test.reorder

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import com.easyapps.currencyConverter.ui.components.DividerHorizontal
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.ReorderableItem
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.detectReorder
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.rememberReorderableLazyListState
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.reorderable
import com.easyapps.currencyConverter.ui.theme.theme.CustomTheme

@Composable
fun VerticalReorderList() {
    val items = remember { mutableStateOf(List(100) { it }) }
    val state = rememberReorderableLazyListState(
        onMove = { from, to ->
            println("onMove from = $from, to = $to")
            items.value = items.value.toMutableList().apply {
                add(to.index, removeAt(from.index))
            }
        },
        onDragEnd = { startIndex, endIndex ->
            println("onDragEnd startIndex = $startIndex, endIndex = $endIndex")
        },
        listState = rememberLazyListState(),
        canDragOver = { draggedOver, dragging ->
            draggedOver.index > 5
        }
    )
    Box {
        LazyColumn(
            state = state.listState,
            modifier = Modifier.reorderable(state)
        ) {
            items(items.value, { it }) { item ->
                ReorderableItem(state, orientationLocked = true, key = item) { isDragging ->
                    val elevation = animateDpAsState(if (isDragging) 8.dp else 0.dp)
                    Column(
                        modifier = Modifier
                            .shadow(elevation.value)
                            .background(CustomTheme.colors.surface)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Image(
                                imageVector = Icons.Filled.Menu,
                                contentDescription = "",
                                modifier = Modifier.detectReorder(state)
                            )
                            Text(
                                text = item.toString(),
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }
                        DividerHorizontal()
                    }
                }
            }
        }
    }
}