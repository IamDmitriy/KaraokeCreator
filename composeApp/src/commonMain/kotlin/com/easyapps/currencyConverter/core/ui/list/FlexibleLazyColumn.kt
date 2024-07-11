package com.easyapps.currencyConverter.core.ui.list

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.easyapps.currencyConverter.ui.theme.SpaceSmall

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
    contentPadding: PaddingValues = PaddingValues(all = 0.dp),
    itemsModifier: Modifier = Modifier,
    callback: BaseListCallback? = null,
    verticalArrangement: Arrangement.Vertical = Arrangement.spacedBy(
        space = SpaceSmall
    )
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = contentPadding,
        verticalArrangement = verticalArrangement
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