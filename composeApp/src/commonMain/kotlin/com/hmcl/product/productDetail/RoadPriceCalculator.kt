package com.hmcl.product.productDetail

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.hmcl.product.components.cards.CardViewWithBorder
import com.hmcl.product.components.imageviews.ImageView
import com.hmcl.product.components.paddings.PaddingY
import com.hmcl.product.components.textviews.StyleTransHeading16Bold
import com.hmcl.product.components.textviews.StyleTransTitle12Bold
import com.hmcl.product.components.textviews.TextView
import com.hmcl.product.components.extensions.clickDebounce
import com.hmcl.product.components.extensions.commonShadow
import com.hmcl.product.app.theme.AppColor
import com.hmcl.product.shared.getPlatformType
import com.hmcl.product.util.Constants
import com.hmcl.product.components.buttons.RoundedButton
import org.jetbrains.compose.resources.DrawableResource
import productpage.composeapp.generated.resources.Res
import productpage.composeapp.generated.resources.animation_forward_icon
import productpage.composeapp.generated.resources.red_drop_down_icon

@Composable
fun RoadPriceCalculator(isBikePremium: Boolean) {
    val elevation = if (getPlatformType().equals(Constants.IOS, ignoreCase = true)) 0 else 2
    val baseModifier =
        Modifier
            .padding(horizontal = 24.dp)
            .then(
                if (getPlatformType().equals(Constants.IOS, ignoreCase = true)) {
                    Modifier.commonShadow(16, elevation = 4)
                } else {
                    Modifier
                }
            )
    CardViewWithBorder(
        modifier = baseModifier,
        backgroundColor = AppColor.White,
        borderColor = AppColor.dividerColor,
        fullSize = false,
        elevation = elevation
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            PaddingY(24)
            ConfigureBikeText("On road price calculator", horizontal = 0, isBikePremium)
            PaddingY(12)
            StateCityDropDown()
            PaddingY(16)
            AmountCTAButton()
            PaddingY(24)
        }
    }
}

@Composable
fun AmountCTAButton(onClick: (() -> Unit)? = null) {
    RoundedButton(
        buttonText = "₹${"96,425"}*",
        modifier =
            Modifier.fillMaxWidth().clickDebounce {
                onClick?.invoke()
            },
        borderColor = AppColor.brandOrange,
        backgroundColor = AppColor.cardColorSecondary,
        textColor = AppColor.textColorPrimary,
        textStyle = StyleTransHeading16Bold(),
        cornerRadius = 10,
        verticalPadding = 16
    )
}

@Composable
fun StateCityDropDown() {
    val stateCityMap =
        mapOf(
            "Gujarat" to listOf("Ahmedabad", "Surat", "Vadodara"),
            "Karnataka" to listOf("Bengaluru", "Mysuru", "Mangaluru"),
            "Delhi" to listOf("New Delhi", "Dwarka", "Rohini")
        )

    var selectedState by remember { mutableStateOf("") }
    var selectedCity by remember { mutableStateOf("") }
    var isStateDropdownExpanded by remember { mutableStateOf(false) }
    var isCityDropdownExpanded by remember { mutableStateOf(false) }

    val cities = stateCityMap[selectedState] ?: emptyList()

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        GenericDropdownBox(
            optionsList = stateCityMap.keys.toList(),
            selectedValue = selectedState,
            isExpanded = isStateDropdownExpanded,
            onExpandedChange = { expanded ->
                isStateDropdownExpanded = expanded
            },
            onValueSelected = { value ->
                selectedState = value
                selectedCity = ""
                isStateDropdownExpanded = false
            },
            placeholderText = "State",
            modifier = Modifier.weight(1f)
        )

        GenericDropdownBox(
            optionsList = cities,
            selectedValue = selectedCity,
            isExpanded = isCityDropdownExpanded,
            onExpandedChange = { expanded ->
                isCityDropdownExpanded = expanded
            },
            onValueSelected = { value ->
                selectedCity = value
                isCityDropdownExpanded = false
            },
            placeholderText = "City",
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun GenericDropdownBox(
    modifier: Modifier = Modifier,
    optionsList: List<String?>? = null,
    selectedValue: String,
    isExpanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onValueSelected: (String) -> Unit,
    placeholderText: String,
    labelTextBgColor: Color = AppColor.dividerColor,
    showBackgroundColor: Boolean = false,
    placeholderColor: Color = AppColor.textColorPrimary,
    textStyle: TextStyle = StyleTransTitle12Bold(),
    isCity: Boolean = false,
    selectedStateValue: String = "",
    trailingIcon: DrawableResource = Res.drawable.red_drop_down_icon,
    isShadowEnable: Boolean = false,
) {
    val itemHeight = 56.dp
    val maxVisibleItems = 5
    val maxHeight = itemHeight * maxVisibleItems

    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current

    fun hideKeyboardAndClearFocus() {
        keyboardController?.hide()
        focusManager.clearFocus()
    }

    Column(
        modifier =
            modifier
                .fillMaxWidth()
                .clickDebounce {
                    hideKeyboardAndClearFocus()
                    onExpandedChange(true)
                }
    ) {
        ClickableBoxWithLabel(
            trailingIcon = trailingIcon,
            placeholderText = placeholderText,
            placeholderColor = placeholderColor,
            labelText = placeholderText,
            textStyle = textStyle,
            showLabel = false,
            textValue = selectedValue,
            cornerRadius = 16,
            labelStartPadding = 16,
            showBackgroundColor = showBackgroundColor,
            onBoxClick = {
                hideKeyboardAndClearFocus()
                onExpandedChange(true)
            },
            modifier = Modifier.height(56.dp),
            labelTextBgColor = labelTextBgColor,
            trialImageModifier = Modifier.size(width = 12.dp, height = 6.dp),
            isShadowEnable = isShadowEnable
        )
        if (isCity && selectedStateValue.isEmpty()) {
            PaddingY(4)
            TextView(
                "Please select state first",
                textStyle =
                    StyleTransTitle12Bold(),
                textColor = AppColor.dividerColor,
                modifier = Modifier.padding(start = 16.dp)
            )
        }

        if (isExpanded) {
            Card(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .heightIn(max = maxHeight)
                        .background(AppColor.White),
                elevation = CardDefaults.cardElevation(4.dp),
                colors = CardDefaults.cardColors(containerColor = AppColor.White)
            ) {
                LazyColumn {
                    items(optionsList ?: emptyList()) { item ->
                        Box(
                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .height(itemHeight)
                                    .clickDebounce {
                                        if (item != null) {
                                            hideKeyboardAndClearFocus()
                                            onExpandedChange(false)
                                            onValueSelected(item)
                                        }
                                    }.padding(horizontal = 16.dp, vertical = 12.dp)
                        ) {
                            TextView(
                                text = item,
                                textStyle = StyleTransTitle12Bold(),
                                textColor = AppColor.textColorPrimary
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ClickableBoxWithLabel(
    placeholderText: String,
    textValue: String?,
    labelText: String,
    showLabel: Boolean,
    onBoxClick: () -> Unit,
    modifier: Modifier = Modifier,
    trailingIcon: DrawableResource = Res.drawable.animation_forward_icon,
    leadingIcon: DrawableResource = Res.drawable.animation_forward_icon,
    paddingValue: Dp = 18.dp,
    textColor: Color = AppColor.textColorPrimary,
    placeholderColor: Color = AppColor.textColorPrimary,
    tintColor: Color? = null,
    showTrailingIcon: Boolean = true,
    showLeadingImage: Boolean = false,
    labelStartPadding: Int = 40,
    cornerRadius: Int = 0,
    textStyle: TextStyle = StyleTransTitle12Bold(),
    showBackgroundColor: Boolean = true,
    labelTextBgColor: Color = AppColor.dividerColor,
    trialImageModifier: Modifier = Modifier.size(24.dp),
    isShadowEnable: Boolean = false,
) {
    Box {
        Box(
            modifier =
                if (isShadowEnable) {
                    modifier
                        .fillMaxWidth()
                        .commonShadow(16, elevation = 4)
                        .background(AppColor.White)
                        .border(
                            width = 1.dp,
                            color = AppColor.dividerColor,
                            shape = RoundedCornerShape(cornerRadius.dp)
                        ).padding(paddingValue)
                        .clickDebounce { onBoxClick() }
                } else {
                    modifier
                        .fillMaxWidth()
                        .border(
                            width = 1.dp,
                            color = AppColor.dividerColor,
                            shape = RoundedCornerShape(cornerRadius.dp)
                        ).padding(paddingValue)
                        .clickDebounce { onBoxClick() }
                }
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (showLeadingImage) {
                    ImageView(
                        imageRes = leadingIcon,
                        width = 24,
                        height = 24,
                        tintColor = tintColor,
                        modifier =
                            Modifier.clickable {
                                onBoxClick()
                            }
                    )
                }
                if (!textValue.isNullOrEmpty()) {
                    TextView(
                        text = textValue,
                        textColor = textColor,
                        maxLine = 1,
                        overflow = TextOverflow.Ellipsis,
                        rowModifier = Modifier.weight(1f),
                        textStyle = textStyle
                    )
                } else {
                    TextView(
                        text = placeholderText,
                        textColor = placeholderColor,
                        rowModifier = Modifier.weight(1f),
                        textStyle = textStyle
                    )
                }
                if (showTrailingIcon) {
                    ImageView(
                        imageRes = trailingIcon,
                        tintColor = tintColor,
                        modifier =
                            trialImageModifier.clickDebounce {
                                onBoxClick()
                            },
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }
        if (showLabel) {
            LabelText(
                label = labelText,
                showBackgroundColor = showBackgroundColor,
                modifier = Modifier.padding(start = labelStartPadding.dp).offset(y = (-10).dp),
                labelTextBgColor = labelTextBgColor
            )
        }
    }
}

@Composable
fun LabelText(
    label: String,
    modifier: Modifier,
    showBackgroundColor: Boolean = true,
    labelTextColor: Color = AppColor.dividerColor,
    labelTextBgColor: Color,
) {
    Box(
        modifier =
            modifier
                .background(
                    color =
                        if (showBackgroundColor) {
                            labelTextBgColor
                        } else {
                            Color.White
                        }
                ).padding()
    ) {
        TextView(
            text = label,
            textColor = labelTextColor,
            textStyle = StyleTransTitle12Bold(),
            modifier = Modifier.padding(top = 2.dp, bottom = 2.dp, start = 5.dp, end = 5.dp)
        )
    }
}
