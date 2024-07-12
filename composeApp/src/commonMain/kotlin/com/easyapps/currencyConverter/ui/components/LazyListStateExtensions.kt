package com.easyapps.currencyConverter.ui.components

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.easyapps.currencyConverter.ui.components.models.VerticalScrollDirection

@Composable
fun LazyListState.verticalScrollingDirection(): VerticalScrollDirection? {
    var previousIndex by remember(this) { mutableStateOf(firstVisibleItemIndex) }
    var previousScrollOffset by remember(this) { mutableStateOf(firstVisibleItemScrollOffset) }
    return remember(this) {
        derivedStateOf {
            when {
                previousIndex > firstVisibleItemIndex -> VerticalScrollDirection.TO_TOP
                previousIndex < firstVisibleItemIndex -> VerticalScrollDirection.TO_BOTTOM
                else -> when {
                    previousScrollOffset > firstVisibleItemScrollOffset -> VerticalScrollDirection.TO_TOP
                    previousScrollOffset < firstVisibleItemScrollOffset -> VerticalScrollDirection.TO_BOTTOM
                    else -> null
                }
            }.also {
                previousIndex = firstVisibleItemIndex
                previousScrollOffset = firstVisibleItemScrollOffset
            }
        }
    }.value
}