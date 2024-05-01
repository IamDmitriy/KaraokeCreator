package com.example.olimpcasino.core.ui.textWrapper

import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper
import com.easyapps.currencyConverter.core.common.textWrapper.toTextWrapper

data class MultiTextWrapper(
    private val prefix: TextWrapper = EmptyTextWrapper,
    private val postfix: TextWrapper = EmptyTextWrapper,
    private val separator: TextWrapper = " ".toTextWrapper(),
    private val textWrappers: List<TextWrapper>
) : TextWrapper {

    override fun unwrap(): String {
        //skip blank and empty texts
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
