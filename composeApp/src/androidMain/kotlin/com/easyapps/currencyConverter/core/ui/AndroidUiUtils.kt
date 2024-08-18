package com.easyapps.currencyConverter.core.ui

import android.content.Context
import android.util.TypedValue
import androidx.compose.ui.unit.Dp

fun Dp.toPx(context: Context): Float {
    return value.dpToPx(context = context)
}

fun Float.dpToPx(context: Context): Float {
    return TypedValue.applyDimension(
        TypedValue.COMPLEX_UNIT_DIP,
        this,
        context.resources.displayMetrics
    )
}