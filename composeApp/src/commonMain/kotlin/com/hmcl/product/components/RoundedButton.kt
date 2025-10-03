package com.hmcl.product.components.buttons

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.hmcl.product.app.theme.AppColor
import com.hmcl.product.app.theme.AppColor.textColorSecondary
import com.hmcl.product.components.textviews.StyleBody12Regular
import com.hmcl.product.components.textviews.TextView
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun RoundedButton(
    buttonText: String,
    buttonAnnotatedText: AnnotatedString? = null,
    leftImage: DrawableResource? = null,
    leftImagePadding: Int = 4,
    leftImageTint: Color? = null,
    borderColor: Color,
    cornerRadius: Int = 20,
    textColor: Color? = null,
    backgroundColor: Color = Color.White,
    modifier: Modifier? = null,
    imageModifier: Modifier = Modifier,
    textModifier: Modifier = Modifier,
    verticalPadding: Int = 14,
    horizontalPadding: Int = 18,
    elevation: Int = 0,
    borderGradient: Brush? = null,
    textStyle: TextStyle = StyleBody12Regular(),
) {
    val borderStroke =
        if (borderGradient != null) {
            BorderStroke(.5.dp, borderGradient)
        } else {
            BorderStroke(.5.dp, borderColor)
        }
    Card(
        shape = RoundedCornerShape(cornerRadius.dp),
        border = borderStroke,
        elevation = CardDefaults.cardElevation(defaultElevation = elevation.dp),
        colors =
            CardColors(
                contentColor = AppColor.Transparent,
                containerColor = backgroundColor,
                disabledContainerColor = Color.Unspecified,
                disabledContentColor = Color.Unspecified
            ),
        modifier = modifier?.width(IntrinsicSize.Max) ?: Modifier.width(IntrinsicSize.Max)
    ) {
        Box(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = horizontalPadding.dp, vertical = verticalPadding.dp)
        ) {
            Row(
                Modifier.align(Alignment.Center),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (leftImage != null) {
                    Image(
                        painter = painterResource(leftImage),
                        contentDescription = null,
                        modifier = imageModifier.height(18.dp).width(18.dp),
                        alignment = Alignment.Center,
                        colorFilter =
                            leftImageTint?.let {
                                ColorFilter.tint(
                                    it
                                )
                            }
                    )
                }
                if (buttonAnnotatedText == null) {
                    TextView(
                        buttonText,
                        textColor = textColor,
                        textStyle = textStyle,
                        modifier =
                            textModifier
                                .padding(start = if (leftImage != null) leftImagePadding.dp else 0.dp)
                                .wrapContentWidth()
                    )
                } else {
                    Text(
                        buttonAnnotatedText,
                        modifier =
                            textModifier
                                .padding(start = if (leftImage != null) leftImagePadding.dp else 0.dp)
                                .wrapContentWidth(),
                        color = textColor ?: textColorSecondary,
                        style = textStyle
                    )
                }
            }
        }
    }
}