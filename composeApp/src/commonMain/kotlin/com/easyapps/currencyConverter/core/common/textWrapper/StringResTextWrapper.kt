package com.easyapps.currencyConverter.core.common.textWrapper

import ComposeBridge
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.model.TEXT_WRAPPER_DEBUG_TAG
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.StringResource

@OptIn(ExperimentalResourceApi::class)
data class StringResTextWrapper(private val res: StringResource) : TextWrapper() {

    @OptIn(ExperimentalResourceApi::class)
    override fun unwrap(): String {
        ComposeBridge.stringResorceState.value = res
        val result = ComposeBridge.stringValue.value ?: ""
        log("unwrap res = $res result stringValue = $result", TEXT_WRAPPER_DEBUG_TAG)
        return result
    }

}
