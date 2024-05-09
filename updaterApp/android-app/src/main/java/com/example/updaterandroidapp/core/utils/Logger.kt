package com.example.updaterandroidapp.core.utils

import android.util.Log
import com.example.updaterandroidapp.BuildConfig

object Logger {

    private const val TAG = "AppLogger"

    fun log(message: Any?) {
        log(message = message, tag = TAG)
    }

    fun log(message: Any?, tag: String) {
        val messageAsString = if (message is Throwable) {
            message.stackTraceToString()
        } else {
            message.toString()
        }

        if (messageAsString.isBlank()) {
            return
        }

        var who: String? = null
        var where: String? = null
        val stackTrace = Thread.currentThread().stackTrace
        stackTrace.forEachIndexed { index, stackTraceElement ->
            if (who == null && where == null) {
                if (stackTraceElement.className == Logger::class.java.name) {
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

        if (BuildConfig.DEBUG) {
            print(
                tag = tag,
                message = finalMessage
            )
        }
    }

    private fun print(
        tag: String,
        message: String
    ) {
        val finalTag = tag.ifBlank { TAG }
        if (message.length > 512) {
            Log.d(finalTag, message.substring(startIndex = 0, endIndex = 512))
            print(
                tag = tag,
                message = message.substring(startIndex = 512)
            )
        } else {
            Log.d(finalTag, message)
        }
    }

}