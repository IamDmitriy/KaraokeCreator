package com.easyapps.currencyConverter.core.ui.cmd

import androidx.compose.runtime.Composable
import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper

data class ShareTextCmd(
    val textWrapper: TextWrapper
) : Cmd {

    @Composable
    override fun execute() {
        ShareText(textWrapper = textWrapper)
    }

}

@Composable
expect fun ShareText(textWrapper: TextWrapper)

