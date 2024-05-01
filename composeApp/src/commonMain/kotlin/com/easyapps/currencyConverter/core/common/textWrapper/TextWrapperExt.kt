package com.easyapps.currencyConverter.core.common.textWrapper

import com.example.olimpcasino.core.ui.textWrapper.EmptyTextWrapper

fun String?.toTextWrapper(): TextWrapper {
    this ?: return EmptyTextWrapper
    return StringText(text = this)
}

// TODO куда то в android запихнуть
/*fun @receiver:StringRes Int.toTextWrapper(): TextWrapper {
    return ResText(resId = this)
}*/

operator fun TextWrapper.plus(other: TextWrapper): List<TextWrapper> {
    return listOf(
        this,
        other
    )
}

fun TextWrapper.isNotBlank(): Boolean {
    return unwrap().isNotBlank()
}

fun TextWrapper?.isNullOrBlank(): Boolean {
    this ?: return true
    return unwrap().isBlank()
}
