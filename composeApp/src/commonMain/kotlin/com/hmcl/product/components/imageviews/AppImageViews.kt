package com.hmcl.product.components.imageviews

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.hmcl.product.components.extensions.clickDebounce
import com.hmcl.product.shared.GifView
import com.hmcl.product.util.Constants
import com.hmcl.product.util.getUrlExtension
import com.hmcl.product.util.loadImage
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun ImageView(
    imageRes: DrawableResource,
    width: Int,
    height: Int,
    modifier: Modifier = Modifier,
    tintColor: Color? = null,
) {
    Image(
        painterResource(imageRes),
        null,
        modifier = modifier.size(width.dp, height.dp),
        colorFilter = tintColor?.let { ColorFilter.tint(tintColor) }
    )
}

@Composable
fun ImageView(
    imageRes: DrawableResource? = null,
    imageUrl: String? = null,
    modifier: Modifier = Modifier,
    tintColor: Color? = null,
    contentScale: ContentScale = ContentScale.None,
    error: Painter? = null,
    placeholder: Painter? = null,
    alignment: Alignment = Alignment.Center,
) {
    imageUrl?.let {
        if (it.getUrlExtension().equals(Constants.GIF_EXTENSION, ignoreCase = true)) {
            GifView(modifier = modifier, url = it, contentScale = contentScale)
        } else {
            loadImage(
                url = it,
                contentDescription = null,
                contentScale = contentScale,
                modifier = modifier,
                colorFilter = tintColor?.let { ColorFilter.tint(tintColor) },
                error = error,
                placeholder = placeholder,
                alignment = alignment
            )
        }
    }

    imageRes?.let {
        Image(
            painterResource(it),
            null,
            contentScale = contentScale,
            modifier = modifier,
            colorFilter = tintColor?.let { ColorFilter.tint(tintColor) }
        )
    }
}

@Composable
fun ToolbarUpImage(
    imageRes: DrawableResource,
    imageTint: Color? = null,
    modifier: Modifier = Modifier,
    backCallBack: (() -> Unit)? = null,
) {
    Image(
        painterResource(imageRes),
        null,
        colorFilter = imageTint?.let { ColorFilter.tint(imageTint) },
        modifier =
            modifier
                .padding(start = 12.dp, end = 6.dp)
                .width(42.dp)
                .rotate(90f)
                .clickDebounce{
                    backCallBack?.invoke()
                }
    )
}


