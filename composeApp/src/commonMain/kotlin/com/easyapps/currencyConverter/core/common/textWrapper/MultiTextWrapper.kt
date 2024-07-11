package com.easyapps.currencyConverter.core.common.textWrapper

import androidx.compose.runtime.Composable
import kotlinx.serialization.Serializable

@Serializable
data class MultiTextWrapper(
    private val prefix: TextWrapper = EmptyTextWrapper,
    private val postfix: TextWrapper = EmptyTextWrapper,
    private val separator: TextWrapper = " ".toTextWrapper(),
    private val textWrappers: List<TextWrapper>
) : TextWrapper() {

    @Composable
    override fun unwrap(): String {
        return textWrappers
            .mapNotNull { textWrapper ->
                textWrapper
                    .unwrap()
                    .takeIf { it.isNotBlank() }
            }.joinToString(
                separator = separator.unwrap(),
                prefix = prefix.unwrap(),
                postfix = postfix.unwrap()
            )
    }
}
