package com.easyapps.currencyConverter.core.common.textWrapper

import ComposeBridge
import com.easyapps.currencyConverter.core.common.utils.log
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.StringResource

@OptIn(ExperimentalResourceApi::class)
data class StringResTextWrapper(private val res: StringResource) : TextWrapper() {

    @OptIn(ExperimentalResourceApi::class)
    override fun unwrap(): String {
        log("$res", "TEXT_WRAPPER_DEBUG_TAG")
        ComposeBridge.mutableState.value = res
        return ComposeBridge.result.value.apply {
            log("$this", "TEXT_WRAPPER_DEBUG_TAG")
        } ?: ""
    }

}
