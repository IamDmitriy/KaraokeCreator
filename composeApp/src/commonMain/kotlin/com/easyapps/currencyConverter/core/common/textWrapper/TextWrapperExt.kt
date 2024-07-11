package com.easyapps.currencyConverter.core.common.textWrapper

import androidx.compose.runtime.Composable

fun String?.toTextWrapper(): TextWrapper {
    this ?: return EmptyTextWrapper
    return StringText(text = this)
}

operator fun TextWrapper.plus(other: TextWrapper): List<TextWrapper> {
    return listOf(
        this,
        other
    )
}

@Composable
fun TextWrapper.isNotBlank(): Boolean {
    return unwrap().isNotBlank()
}

@Composable
fun TextWrapper?.isNullOrBlank(): Boolean {
    this ?: return true
    return unwrap().isBlank()
}
