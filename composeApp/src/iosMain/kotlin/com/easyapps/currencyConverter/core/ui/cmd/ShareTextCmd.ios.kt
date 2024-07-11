package com.easyapps.currencyConverter.core.ui.cmd

import androidx.compose.runtime.Composable
import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper
import platform.UIKit.UIActivityViewController
import platform.UIKit.UIApplication
import platform.UIKit.UIViewController

@Composable
actual fun ShareText(
    textWrapper: TextWrapper
) {
    val activityViewController = UIActivityViewController(
        activityItems = listOf(textWrapper.unwrap()),
        applicationActivities = null
    )

    val viewController: UIViewController = UIApplication
        .sharedApplication
        .keyWindow
        ?.rootViewController
        ?: return

    viewController.presentViewController(
        activityViewController,
        animated = true,
        completion = null
    )
}