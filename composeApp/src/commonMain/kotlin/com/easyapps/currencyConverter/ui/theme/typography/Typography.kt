package com.easyapps.currencyConverter.ui.theme.typography


import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import com.easyapps.currencyConverter.ui.theme.TextSizeBodyLarge
import com.easyapps.currencyConverter.ui.theme.TextSizeBodyMedium
import com.easyapps.currencyConverter.ui.theme.TextSizeBodySmall
import com.easyapps.currencyConverter.ui.theme.TextSizeHeaderLarge
import com.easyapps.currencyConverter.ui.theme.TextSizeHeaderMedium
import com.easyapps.currencyConverter.ui.theme.TextSizeHeaderSmall
import com.easyapps.currencyConverter.ui.theme.TextSizeLabelLarge
import com.easyapps.currencyConverter.ui.theme.TextSizeLabelMedium
import com.easyapps.currencyConverter.ui.theme.TextSizeLabelSmall
import com.easyapps.currencyConverter.ui.theme.typography.model.MainTypography
import com.easyapps.currencyConverter.ui.theme.typography.model.Sizes
import com.easyapps.currencyConverter.ui.theme.typography.model.Weights

val mainTypography = MainTypography(
    header = Sizes(
        largeSize = Weights(
            weightBold = TextStyle(
                fontSize = TextSizeHeaderLarge,
                fontWeight = FontWeight.Bold
            ),
            weightMedium = TextStyle(
                fontSize = TextSizeHeaderLarge,
                fontWeight = FontWeight.Medium
            ),
            weightRegular = TextStyle(
                fontSize = TextSizeHeaderLarge,
                fontWeight = FontWeight.Normal
            )
        ),
        mediumSize = Weights(
            weightBold = TextStyle(
                fontSize = TextSizeHeaderMedium,
                fontWeight = FontWeight.Bold
            ),
            weightMedium = TextStyle(
                fontSize = TextSizeHeaderMedium,
                fontWeight = FontWeight.Medium
            ),
            weightRegular = TextStyle(
                fontSize = TextSizeHeaderMedium,
                fontWeight = FontWeight.Normal
            )
        ),
        smallSize = Weights(
            weightBold = TextStyle(
                fontSize = TextSizeHeaderSmall,
                fontWeight = FontWeight.Bold
            ),
            weightMedium = TextStyle(
                fontSize = TextSizeHeaderSmall,
                fontWeight = FontWeight.Medium
            ),
            weightRegular = TextStyle(
                fontSize = TextSizeHeaderSmall,
                fontWeight = FontWeight.Normal
            )
        )
    ),
    body = Sizes(
        largeSize = Weights(
            weightBold = TextStyle(
                fontSize = TextSizeBodyLarge,
                fontWeight = FontWeight.Bold
            ),
            weightMedium = TextStyle(
                fontSize = TextSizeBodyLarge,
                fontWeight = FontWeight.Medium
            ),
            weightRegular = TextStyle(
                fontSize = TextSizeBodyLarge,
                fontWeight = FontWeight.Normal
            )
        ),
        mediumSize = Weights(
            weightBold = TextStyle(
                fontSize = TextSizeBodyMedium,
                fontWeight = FontWeight.Bold
            ),
            weightMedium = TextStyle(
                fontSize = TextSizeBodyMedium,
                fontWeight = FontWeight.Medium
            ),
            weightRegular = TextStyle(
                fontSize = TextSizeBodyMedium,
                fontWeight = FontWeight.Normal
            )
        ),
        smallSize = Weights(
            weightBold = TextStyle(
                fontSize = TextSizeBodySmall,
                fontWeight = FontWeight.Bold
            ),
            weightMedium = TextStyle(
                fontSize = TextSizeBodySmall,
                fontWeight = FontWeight.Medium
            ),
            weightRegular = TextStyle(
                fontSize = TextSizeBodySmall,
                fontWeight = FontWeight.Normal
            )
        )
    ),
    label = Sizes(
        largeSize = Weights(
            weightBold = TextStyle(
                fontSize = TextSizeLabelLarge,
                fontWeight = FontWeight.Bold
            ),
            weightMedium = TextStyle(
                fontSize = TextSizeLabelLarge,
                fontWeight = FontWeight.Medium
            ),
            weightRegular = TextStyle(
                fontSize = TextSizeLabelLarge,
                fontWeight = FontWeight.Normal
            )
        ),
        mediumSize = Weights(
            weightBold = TextStyle(
                fontSize = TextSizeLabelMedium,
                fontWeight = FontWeight.Bold
            ),
            weightMedium = TextStyle(
                fontSize = TextSizeLabelMedium,
                fontWeight = FontWeight.Medium
            ),
            weightRegular = TextStyle(
                fontSize = TextSizeLabelMedium,
                fontWeight = FontWeight.Normal
            )
        ),
        smallSize = Weights(
            weightBold = TextStyle(
                fontSize = TextSizeLabelSmall,
                fontWeight = FontWeight.Bold
            ),
            weightMedium = TextStyle(
                fontSize = TextSizeLabelSmall,
                fontWeight = FontWeight.Medium
            ),
            weightRegular = TextStyle(
                fontSize = TextSizeLabelSmall,
                fontWeight = FontWeight.Normal
            )
        )
    )
)