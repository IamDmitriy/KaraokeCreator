package com.easyapps.currencyConverter.core.ui.list

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.compose.ui.Modifier

@Stable
interface BaseListCallback

@Immutable
abstract class BaseListItem {
    abstract val itemId: Any
    open val itemType: Int = this::class.hashCode()

    @Composable
    abstract fun Component(
        callback: BaseListCallback?,
        modifier: Modifier
    )

    fun getUniqueId(): String {
        return itemId.toString() + itemType.toString()
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun BaseLazyColumn(
    items: List<BaseListItem>,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues,
    itemsModifier: Modifier = Modifier,
    callback: BaseListCallback?,
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = contentPadding
    ) {
        items(
            items = items,
            key = { it.getUniqueId() },
            contentType = { it.itemType }
        ) { item ->
            item.Component(
                modifier = itemsModifier.animateItemPlacement(),
                callback = callback
            )
        }
    }
}