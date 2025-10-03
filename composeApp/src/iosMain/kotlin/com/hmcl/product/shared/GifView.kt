package com.hmcl.product.shared

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.viewinterop.UIKitInteropInteractionMode
import androidx.compose.ui.viewinterop.UIKitInteropProperties
import androidx.compose.ui.viewinterop.UIKitViewController
import com.hmcl.kogs.service.gifUIViewController
import platform.UIKit.UIColor

@OptIn(ExperimentalComposeUiApi::class)
@Composable
actual fun GifView(
    modifier: Modifier,
    url: String,
    contentScale: ContentScale,
) {
    UIKitViewController(
        modifier = modifier.fillMaxSize().background(Color.Transparent),
        factory = {
            val gifView = gifUIViewController(url, contentScale)
            gifView.view.backgroundColor = UIColor.clearColor
            gifView.view.userInteractionEnabled = false
            gifView

//            UIViewController()
        },
        properties =
            UIKitInteropProperties(
                interactionMode = UIKitInteropInteractionMode.NonCooperative,
                isNativeAccessibilityEnabled = true
            ),
        update = { view ->
            view.view.backgroundColor = UIColor.clearColor
            view.view.userInteractionEnabled = false
        }
    )
}
