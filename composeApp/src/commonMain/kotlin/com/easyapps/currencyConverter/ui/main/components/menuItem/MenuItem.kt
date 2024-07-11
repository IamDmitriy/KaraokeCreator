package com.easyapps.currencyConverter.ui.main.components.menuItem

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.easyapps.currencyConverter.core.ui.list.BaseListCallback
import com.easyapps.currencyConverter.core.ui.list.BaseListItem
import com.easyapps.currencyConverter.ui.main.MainScreenEvent
import com.easyapps.currencyConverter.ui.main.MenuItemListener
import com.easyapps.currencyConverter.ui.theme.SpaceNormal
import com.easyapps.currencyConverter.ui.theme.SpaceSmall
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource


data class MenuItem @OptIn(ExperimentalResourceApi::class) constructor(
    override val itemId: String,
    val icon: DrawableResource,
    val label: StringResource,
    val isSelected: Boolean,
    val menuItemEvent: MainScreenEvent
) : BaseListItem() {

    @OptIn(ExperimentalResourceApi::class)
    @Composable
    override fun Component(callback: BaseListCallback?, modifier: Modifier) {
        NavigationDrawerItem(
            modifier = modifier,
            icon = {
                Icon(
                    painter = painterResource(resource = icon),
                    contentDescription = null
                )
            },
            label = {
                Text(
                    text = stringResource(resource = label)
                )
            },
            selected = isSelected,
            onClick = {
                (callback as? MenuItemListener)?.onClicked(
                    item = this
                )
            }
        )
    }
}

@Composable
fun DrawerHeadline(
    modifier: Modifier = Modifier,
    text: String
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = SpaceNormal)
            .padding(vertical = SpaceSmall)
            .height(height = 56.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            modifier = Modifier
                .fillMaxWidth(),
            text = text,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1
        )
    }
}