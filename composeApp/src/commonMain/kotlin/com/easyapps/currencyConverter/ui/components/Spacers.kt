package com.easyapps.currencyConverter.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.easyapps.currencyConverter.ui.theme.SpaceNormal
import com.easyapps.currencyConverter.ui.theme.SpaceSmall
import com.easyapps.currencyConverter.ui.theme.SpaceThin

@Composable
fun SpacerVertical(size: Dp) = Spacer(modifier = Modifier.width(width = size))

@Composable
fun SpacerHorizontal(size: Dp) = Spacer(modifier = Modifier.height(height = size))

@Composable
fun SpacerVerticalNormal() = SpacerVertical(size = SpaceNormal)

@Composable
fun SpacerVerticalSmall() = SpacerVertical(size = SpaceSmall)

@Composable
fun SpacerHorizontalNormal() = SpacerHorizontal(size = SpaceNormal)

@Composable
fun SpacerHorizontalSmall() = SpacerHorizontal(size = SpaceSmall)

@Composable
fun SpacerHorizontalThin() = SpacerHorizontal(size = SpaceThin)



