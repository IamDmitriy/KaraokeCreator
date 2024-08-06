package com.easyapps.currencyConverter.ui.rates2.components.rateItem

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import com.easyapps.currencyConverter.ui.components.SpacerVertical
import com.easyapps.currencyConverter.ui.theme.IconSizeNormal
import com.easyapps.currencyConverter.ui.theme.SpaceLarge
import com.easyapps.currencyConverter.ui.theme.SpaceNormal
import com.easyapps.currencyConverter.ui.theme.theme.CustomTheme
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.ic_pin
import currencyconverter.composeapp.generated.resources.ic_pin_filled
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

@Composable
@OptIn(ExperimentalMaterial3Api::class, ExperimentalResourceApi::class)
fun RateItemBackground(
    isPinned: Boolean,
    targetValue: SwipeToDismissBoxValue
) {

    val color by animateColorAsState(
        if (isPinned) {
            Color.Red.copy(alpha = 0.3f)
        } else {
            Color.Green.copy(alpha = 0.3f)
        }
    )

    val scale by animateFloatAsState(
        if (targetValue == SwipeToDismissBoxValue.Settled) 0.75f else 1f
    )

    Row(
        modifier = Modifier
            .fillMaxSize()
    ) {
        SpacerVertical(size = SpaceLarge)
        Surface(
            color = color,
            shape = CustomTheme.shapes.medium,
            modifier = Modifier
                .weight(weight = 1.0f)
                .fillMaxHeight()
        ) {
            Box(
                modifier = Modifier
                    .padding(end = SpaceNormal)
            ) {
                Icon(
                    modifier = Modifier.align(
                        alignment = Alignment.CenterEnd
                    ).size(size = IconSizeNormal)
                        .scale(scale),
                    painter = painterResource(
                        resource = if (isPinned) Res.drawable.ic_pin else Res.drawable.ic_pin_filled
                    ),
                    contentDescription = null
                )
            }
        }
    }
}