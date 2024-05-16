package com.easyapps.currencyConverter.ui.theme.typography


import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import com.easyapps.currencyConverter.ui.theme.TextSizeHeadingL
import com.easyapps.currencyConverter.ui.theme.typography.model.Body
import com.easyapps.currencyConverter.ui.theme.typography.model.Header
import com.easyapps.currencyConverter.ui.theme.typography.model.MainTypography
import com.easyapps.currencyConverter.ui.theme.typography.model.Weight

val mainTypography = MainTypography(
    header = Header(
        large = Weight(
            bold = TextStyle(
                fontSize = TextSizeHeadingL,
                fontWeight = FontWeight.Bold

            ),
            medium = TextStyle(
                fontSize = TextSizeHeadingL,
                fontWeight = FontWeight.Medium
            ),
            regular = TextStyle(
                fontSize = TextSizeHeadingL,
                fontWeight = FontWeight.Normal
            )
        ),
        medium =,
        regular =
    ),
    body = Body(
        large =,
        medium =,
        regular =
    )
)