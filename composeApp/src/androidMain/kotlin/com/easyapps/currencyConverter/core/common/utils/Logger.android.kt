package com.easyapps.currencyConverter.core.common.utils

import android.util.Log
import com.easyapps.currencyConverter.core.common.isDebug

actual fun log(message: Any?, tag: String) {
    if (!isDebug()) return

    val messageAsString = if (message is Throwable) {
        message.stackTraceToString()
    } else {
        message.toString()
    }

    if (messageAsString.isBlank()) return

    var who: String? = null
    var where: String? = null

    val stackTrace = Thread.currentThread().stackTrace
    stackTrace.forEachIndexed { index, stackTraceElement ->
        if (who == null && where == null) {
            if (stackTraceElement.className == "LoggerKt") {
                val next = stackTrace.getOrNull(index = index + 1)
                if (next != null) {
                    who = next.className.split(".")
                        .lastOrNull()
                        ?.replace(oldValue = "$", newValue = ".")
                        ?.split(".")
                        ?.firstOrNull()
                    where = next.methodName
                }
            }
        }
    }

    val whoResult = who
    val whereResult = where
    val finalMessage = if (whoResult != null && whereResult != null) {
        "${whoResult}.${whereResult}() -> $messageAsString"
    } else {
        messageAsString
    }

    Log.d(tag, finalMessage)
}