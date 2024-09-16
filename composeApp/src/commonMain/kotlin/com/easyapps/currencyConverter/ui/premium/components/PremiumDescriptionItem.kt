package com.easyapps.currencyConverter.ui.premium.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper
import com.easyapps.currencyConverter.core.ui.list.BaseListCallback
import com.easyapps.currencyConverter.core.ui.list.BaseListItem
import com.easyapps.currencyConverter.ui.components.SpacerHorizontalThin
import com.easyapps.currencyConverter.ui.theme.theme.CustomTheme
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.ic_done
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

data class PremiumDescriptionItem(
    override val itemId: Int,
    val title: TextWrapper,
    val subtitle: TextWrapper?
) : BaseListItem() {

    @OptIn(ExperimentalResourceApi::class)
    @Composable
    override fun Component(callback: BaseListCallback?, modifier: Modifier) {
        Column(modifier = modifier) {
            Row {
                Icon(
                    tint = CustomTheme.colors.positive,
                    painter = painterResource(resource = Res.drawable.ic_done),
                    contentDescription = null
                )

                Text(
                    modifier = Modifier
                        .weight(weight = 1f),
                    text = title.unwrap(),
                    style = MaterialTheme.typography.titleSmall
                )
            }
            SpacerHorizontalThin()

            Text(
                modifier = Modifier
                    .weight(weight = 1f),
                text = title.unwrap(),
                style = MaterialTheme.typography.bodySmall
            )

        }
    }
}