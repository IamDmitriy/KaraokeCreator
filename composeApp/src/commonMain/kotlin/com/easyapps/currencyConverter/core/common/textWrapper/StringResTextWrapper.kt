package com.easyapps.currencyConverter.core.common.textWrapper

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalResourceApi::class)
data class StringResTextWrapper(
    private val res: StringResource,
    private val args: List<Any> = emptyList()
) : TextWrapper() {

    @Composable
    override fun unwrap(): String {
        return if (args.isEmpty()) {
            stringResource(
                resource = res
            )
        } else {
            stringResource(
                resource = res,
                formatArgs = args.toTypedArray()
            )
        }
    }

}
