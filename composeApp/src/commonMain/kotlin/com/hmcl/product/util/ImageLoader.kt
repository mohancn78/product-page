package com.hmcl.product.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.DefaultAlpha
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale


@Composable
fun loadImage(
    url: String?,
    contentDescription: String? = null,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Fit,
    placeholder: Painter? = null,
    alpha: Float = DefaultAlpha,
    error: Painter? = null,
    tintColor: Color? = null,
    colorFilter: ColorFilter? = null,
    alignment: Alignment = Alignment.Center,
) {
    coil3.compose.AsyncImage(
        modifier = modifier,
        model = url,
        contentDescription = contentDescription,
        contentScale = contentScale,
        placeholder = placeholder,
        alpha = alpha,
        error = error,
        alignment = alignment,
        colorFilter = colorFilter,
        onError = {
            // update state
        },
        onLoading = { error ->
            println("Async Image Loading- $error")
            // update state
        },
        onSuccess = {
            // update state
        }
    )
}
