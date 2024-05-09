package com.easyapps.currencyConverter.core.common.textWrapper

import ComposeBridge
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.StringResource

@OptIn(ExperimentalResourceApi::class)
data class StringResTextWrapper(private val res: StringResource) : TextWrapper() {

    @OptIn(ExperimentalResourceApi::class)
    override fun unwrap(): String {
        ComposeBridge.mutableState.value = res
        return ComposeBridge.result.value ?: ""
    }

}
