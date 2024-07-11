package com.easyapps.currencyConverter.ui.main.components.menuItem

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper
import com.easyapps.currencyConverter.core.ui.list.BaseListCallback
import com.easyapps.currencyConverter.core.ui.list.BaseListItem
import com.easyapps.currencyConverter.ui.theme.SpaceSmall

data class LabelMenuItem(
    override val itemId: Int,
    val textTW: TextWrapper
) : BaseListItem() {

    @Composable
    override fun Component(callback: BaseListCallback?, modifier: Modifier) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(height = 56.dp)
                .padding(vertical = SpaceSmall),
            contentAlignment = Alignment.Center
        ) {
            Text(
                modifier = modifier,
                text = textTW.unwrap(),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

}