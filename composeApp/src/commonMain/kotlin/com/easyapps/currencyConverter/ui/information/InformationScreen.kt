package com.easyapps.currencyConverter.ui.information

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.style.TextAlign
import com.easyapps.currencyConverter.core.common.language.getLanguageValue
import com.easyapps.currencyConverter.core.di.koinViewModel
import com.easyapps.currencyConverter.data.repository.remoteSettings.models.InformationSettings
import com.easyapps.currencyConverter.ui.components.SpacerHorizontalNormal
import com.easyapps.currencyConverter.ui.components.SpacerHorizontalSmall
import com.easyapps.currencyConverter.ui.theme.SpaceNormal
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.legal_information
import currencyconverter.composeapp.generated.resources.premium_button_text
import currencyconverter.composeapp.generated.resources.privacy_policy
import currencyconverter.composeapp.generated.resources.terms_of_use
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.stringResource

@Composable
fun InformationScreen(
    onNavToPremiumClicked: () -> Unit,
    modifier: Modifier = Modifier
) {

    val localUriHandler = LocalUriHandler.current

    val viewModel: InformationViewModel = koinViewModel()

    InformationScreenContent(
        modifier = modifier,
        uiState = viewModel.uiStateFlow.collectAsState().value,
        onNavToPremiumClicked = onNavToPremiumClicked,
        onUrlButtonClicked = {
            localUriHandler.openUri(it)
        }
    )
}

@Composable
fun InformationScreenContent(
    modifier: Modifier,
    uiState: InformationUIState,
    onNavToPremiumClicked: () -> Unit,
    onUrlButtonClicked: (url: String) -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = SpaceNormal)
            .verticalScroll(state = rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val settings = uiState.informationSettings

        val textBlock = settings.textBlock

        if (textBlock.isVisible) {
            TextBlockContent(
                textBlock = textBlock,
                onNavToPremiumClicked = onNavToPremiumClicked
            )
        }

        val rulesBlock = settings.rulesBlock

        if (rulesBlock.isVisible) {
            SpacerHorizontalNormal()
            RulesBlockContent(
                rulesBlock = rulesBlock,
                onUrlButtonClicked = onUrlButtonClicked
            )
        }
    }
}

@OptIn(ExperimentalResourceApi::class)
@Composable
private fun TextBlockContent(
    textBlock: InformationSettings.TextBlock,
    onNavToPremiumClicked: () -> Unit
) {

    val titleText = textBlock.titleLangMap.getLanguageValue()
    if (titleText != null) {
        Text(
            modifier = Modifier
                .fillMaxWidth(),
            text = titleText,
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center
        )
    }

    val bodyText = textBlock.bodyLangMap.getLanguageValue()
    if (bodyText != null) {
        Text(
            modifier = Modifier
                .fillMaxWidth(),
            text = bodyText,
            style = MaterialTheme.typography.bodyMedium,
        )
    }

    if (textBlock.isButtonVisible) {
        SpacerHorizontalSmall()

        Button(
            onClick = onNavToPremiumClicked,
        ) {
            Text(
                text = stringResource(Res.string.premium_button_text)
            )
        }
    }

}

@OptIn(ExperimentalResourceApi::class)
@Composable
private fun RulesBlockContent(
    rulesBlock: InformationSettings.RulesBlock,
    onUrlButtonClicked: (url: String) -> Unit
) {

    Text(
        modifier = Modifier
            .fillMaxWidth(),
        text = stringResource(Res.string.legal_information),
        style = MaterialTheme.typography.titleMedium,
        textAlign = TextAlign.Center
    )

    SpacerHorizontalSmall()

    TextButton(
        onClick = {
            val url = rulesBlock.termsOfServiceUrlLangMap.getLanguageValue()
            if (url != null) {
                onUrlButtonClicked(url)
            }
        }
    ) {
        Text(
            text = stringResource(Res.string.terms_of_use)
        )
    }

    TextButton(
        onClick = {
            val url = rulesBlock.privacyPolicyUrlLangMap.getLanguageValue()
            if (url != null) {
                onUrlButtonClicked(url)
            }
        }
    ) {
        Text(
            text = stringResource(Res.string.privacy_policy)
        )
    }


}