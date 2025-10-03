package com.hmcl.product.shared

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale

@Composable
expect fun GifView(
    modifier: Modifier,
    url: String,
    contentScale: ContentScale,
)
