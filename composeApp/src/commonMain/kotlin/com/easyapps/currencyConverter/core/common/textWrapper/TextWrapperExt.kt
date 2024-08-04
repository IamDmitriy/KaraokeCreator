package com.easyapps.currencyConverter.core.common.textWrapper

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.StringResource

fun String?.toTextWrapper(): TextWrapper {
    this ?: return EmptyTextWrapper
    return StringTextWrapper(text = this)
}

@OptIn(ExperimentalResourceApi::class)
fun StringResource?.toTextWrapper(): TextWrapper {
    this ?: return EmptyTextWrapper
    return StringResTextWrapper(res = this)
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
