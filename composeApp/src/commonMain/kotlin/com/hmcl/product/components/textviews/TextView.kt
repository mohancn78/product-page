package com.hmcl.product.components.textviews

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.hmcl.product.components.imageviews.ImageView
import com.hmcl.product.components.imageviews.ShowLottieFile
import com.hmcl.product.app.theme.AppColor.textColorSecondary
import org.jetbrains.compose.resources.DrawableResource

@Composable
fun TextView(
    text: String? = null,
    textStyle: TextStyle = StyleBody12Regular(),
    textColor: Color? = null,
    modifier: Modifier = Modifier,
    textDecoration: TextDecoration = TextDecoration.None,
    overflow: TextOverflow = TextOverflow.Visible,
    fontSize: Int = 12,
    lineHeight: Int = 4,
    textAlign: TextAlign? = null,
    verticalAlignment: Alignment.Vertical = Alignment.CenterVertically,
    maxLine: Int = Int.MAX_VALUE,
    minLine: Int? = null,
    maxLength: Int = Int.MAX_VALUE,
    startImage: @Composable (() -> Unit)? = null,
    endImage: @Composable (() -> Unit)? = null,
    rowModifier: Modifier = Modifier.wrapContentWidth().height(IntrinsicSize.Max),
    isSpaceBetween: Boolean = false,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.Start,
) {
    Row(
        modifier = rowModifier,
        verticalAlignment = verticalAlignment,
        horizontalArrangement = horizontalArrangement
    ) {
        if (startImage != null) {
            startImage()
        }
        Text(
            modifier = modifier,
            text = text?.let { if (it.length > maxLength) "${it.take(maxLength)}..." else it } ?: "",
            style = textStyle,
            color = textColor ?: colorScheme.onBackground,
            minLines = minLine ?: 1,
            maxLines = maxLine,
            /*fontSize = fontSize.sp,
            lineHeight = lineHeight.sp,*/
            textAlign = textAlign,
            textDecoration = textDecoration,
            overflow = overflow
        )

        if (isSpaceBetween) {
            Spacer(modifier = Modifier.weight(1f))
        }

        if (endImage != null) {
            endImage()
        }
    }
}

@Composable
fun TextViewWithLeftImage(
    text: String,
    imageRes: DrawableResource,
    space: Int = 4,
    modifier: Modifier = Modifier,
    imageSize: Pair<Int, Int>? = null,
    type: Int = 0,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        ImageView(imageRes, imageSize?.first ?: 20, imageSize?.second ?: 20, tintColor = textColorSecondary)
        Spacer(Modifier.width(space.dp))
        val textColor = textColorSecondary
        when (type) {
            1 -> TextView(text, StyleBody14Bold(), textColor)
            2 -> TextView(text, StyleTitle14Regular(), textColor)
            3 -> TextView(text, StyleBody12Bold(), textColor)
            4 -> TextView(text, StyleTitle14Medium(), textColor)
            5 -> TextView(text, StyleTransTitle14Bold(), textColor)
            else -> TextView(text, StyleTitle14Medium(), textColor)
        }
    }
}

@Composable
fun TextViewWithLeftGif(
    text: String,
    gifFile: String,
    space: Int = 4,
    modifier: Modifier = Modifier,
    imageSize: Pair<Int, Int>? = null,
    type: Int = 0,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        ShowLottieFile(
            gifFile,
            Modifier.size((imageSize?.first ?: 20).dp, (imageSize?.second ?: 20).dp)
        )
        Spacer(Modifier.width(space.dp))
        val textColor = textColorSecondary
        when (type) {
            1 -> TextView(text, StyleBody14Bold(), textColor)
            2 -> TextView(text, StyleTitle14Regular(), textColor)
            3 -> TextView(text, StyleBody12Bold(), textColor)
            else -> TextView(text, StyleTitle14Medium(), textColor)
        }
    }
}

@Composable
fun SpaceBetweenTextView(
    startContent: @Composable (() -> Unit)? = null,
    endContent: @Composable (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    verticalAlignment: Alignment.Vertical = Alignment.CenterVertically,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.SpaceBetween,
) {
    Row(
        modifier = modifier,
        verticalAlignment = verticalAlignment,
        horizontalArrangement = horizontalArrangement
    ) {
        startContent?.invoke()
        Spacer(modifier = Modifier.weight(1f))
        endContent?.invoke()
    }
}

@Composable
fun StyledTextSpanComponent(
    modifier: Modifier = Modifier,
    primaryText: String,
    spanText: String,
    primaryTextStyle: SpanStyle,
    spanTextStyle: SpanStyle,
) {
    val styledText =
        buildAnnotatedString {
            withStyle(style = primaryTextStyle) {
                append(primaryText)
            }
            withStyle(style = spanTextStyle) {
                append(spanText)
            }
        }

    BasicText(text = styledText, modifier = modifier)
}

