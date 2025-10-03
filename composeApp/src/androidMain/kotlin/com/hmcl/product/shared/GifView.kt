package com.hmcl.product.shared

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage


@OptIn(ExperimentalGlideComposeApi::class)
@Composable
actual fun GifView(
    modifier: Modifier,
    url: String,
    contentScale: ContentScale,
) {
    GlideImage(model = url, modifier = modifier, contentDescription = null, contentScale = contentScale)
}
