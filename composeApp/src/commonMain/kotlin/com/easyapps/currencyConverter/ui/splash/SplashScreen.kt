package com.easyapps.currencyConverter.ui.splash

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.unit.dp
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.core.di.koinViewModel
import com.easyapps.currencyConverter.model.SPLASH_SCREEN_DEBUG_TAG
import com.easyapps.currencyConverter.ui.theme.colors.LocalSystemUIController
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnPrimaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenPrimaryLight
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.app_name
import currencyconverter.composeapp.generated.resources.by_company
import currencyconverter.composeapp.generated.resources.circular_arrows
import currencyconverter.composeapp.generated.resources.usd
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource

@Composable
fun SplashScreen(
    onSuccess: () -> Unit
) {

    LocalSystemUIController.current.setSystemUIConfig(
        systemUIConfig = SystemUIConfig(
            isLightContent = true,
            statusBarColor = greenPrimaryLight,
            navigationBarColor = greenPrimaryLight,
        )
    )

    val viewModel: SplashViewModel = koinViewModel()

    LaunchedEffect(Unit) {
        viewModel.eventsFlow.collect {
            when (it) {
                SplashScreenEvents.OnSuccess -> onSuccess()
                null -> return@collect
            }
        }
    }

    SplashScreenContent(
        listener = viewModel,
        uiState = viewModel.uiStateFlow.collectAsState().value
    )

}

data class SystemUIConfig(
    val isLightContent: Boolean,
    val statusBarColor: Color,
    val navigationBarColor: Color
)

@OptIn(ExperimentalResourceApi::class, ExperimentalAnimationApi::class)
@Composable
fun SplashScreenContent(
    listener: SplashScreenListener,
    uiState: SplashUIState
) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    color = greenPrimaryLight
                ),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(size = 192.dp),
                contentAlignment = Alignment.Center
            ) {
                val animRotation by animateFloatAsState(
                    targetValue = if (uiState.isCircleRotated) 360f else 0f,
                    finishedListener = {
                        log("finishedListener", SPLASH_SCREEN_DEBUG_TAG)
                        listener.onPhaseSuccess()
                    },
                    animationSpec = tween(
                        durationMillis = if (uiState.isCircleRotated) 1000 else 200
                    )
                )

                val rotation = if (uiState.isCircleRotated) animRotation else 0f

                Image(
                    modifier = Modifier
                        .size(size = 150.dp)
                        .rotate(degrees = rotation),
                    imageVector = vectorResource(Res.drawable.circular_arrows),
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(
                        color = greenOnPrimaryLight
                    )
                )

                Image(
                    modifier = Modifier
                        .size(
                            height = 96.dp,
                            width = 47.dp
                        ),
                    imageVector = vectorResource(Res.drawable.usd),
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(
                        color = greenOnPrimaryLight
                    )
                )
            }

            AnimatedVisibility(
                visible = uiState.isLabelVisible,
                enter = fadeIn(
                    tween(durationMillis = 1000)
                ) + expandVertically(),
            ) {
                Column {
                    Text(
                        text = stringResource(resource = Res.string.app_name),
                        color = greenOnPrimaryLight,
                        style = MaterialTheme.typography.headlineMedium,
                    )

                    Text(
                        text = stringResource(resource = Res.string.by_company),
                        color = greenOnPrimaryLight,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                LaunchedEffect(transition.currentState == transition.targetState) {
                    if (uiState.isLabelVisible) {
                        listener.onPhaseSuccess()
                    }
                }
            }
        }
    }
}