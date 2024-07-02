package com.easyapps.currencyConverter.ui.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenPrimaryLight
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.circular_arrows
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.vectorResource

@Composable
fun SplashScreen(onSuccess: () -> Unit) {

    val viewModel: SplashViewModel = viewModel { SplashViewModel() }

    LaunchedEffect(Unit) {
        viewModel.eventsFlow.collect {
            when (it) {
                SplashScreenEvents.OnSuccess -> onSuccess()
            }
        }
    }

    SplashScreenContent(
        listener = viewModel,
        uiState = TODO()
    )

}

@OptIn(ExperimentalResourceApi::class)
@Composable
fun SplashScreenContent(
    listener: SplashScreenListener,
    uiState: SplashUIState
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
        ) {

            Image(
                imageVector = vectorResource(Res.drawable.circular_arrows),
                contentDescription = null
            )

            Box(
                modifier = Modifier
                    .size(size = 176.dp)
                    .clip(shape = CircleShape)
                    .background(color = greenPrimaryLight)
            ) {


            }
        }



        Text(
            text = "todo"
        )

    }
}