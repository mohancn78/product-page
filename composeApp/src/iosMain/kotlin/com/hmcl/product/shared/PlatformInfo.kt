package com.hmcl.product.shared

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.gestures.optOutOfCupertinoOverscroll

actual fun getPlatformType(): String = "Ios"

@OptIn(ExperimentalFoundationApi::class)
actual fun disableUiKitOverscroll() = optOutOfCupertinoOverscroll()
