package com.hmcl.product.util

import com.eygraber.uri.Uri
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlin.io.encoding.Base64
import kotlin.io.encoding.ExperimentalEncodingApi

fun formatToTwoDigits(number: Int): String = if (number < 10) "0$number" else number.toString()

/**Encode string into Base64*/
@OptIn(ExperimentalEncodingApi::class)
fun String.encodeBase64(): String {
    val inputBytes = this.encodeToByteArray()
    return Base64.Default.encode(inputBytes)
}

/**Decode base64 into String*/
@OptIn(ExperimentalEncodingApi::class)
fun String.decodeBase64(): String {
    try {
        val decodedBytes = Base64.Default.decode(this)
        return decodedBytes.decodeToString().replace("+", "%2B")
    } catch (_: IllegalArgumentException) {
    }
    return ""
}

/**Converts data model class into json string
 * @param data - required data which needs to convert into json string
 * @return - converted json string
 * @author - Pooja
 * */
inline fun <reified T : @Serializable Any> toJsonString(data: T): String = Json.encodeToString(data)

/**Converts json string into data model class
 * @return - converted data model
 * @author - Pooja
 * */
inline fun <reified T : @Serializable Any> String.toData(): T? {
    val json =
        Json {
            ignoreUnknownKeys = true
            isLenient = true
        }
    return try {
        json.decodeFromString<T>(this)
    } catch (_: Exception) {
        null
    }
}

/**extract digit chars only from string and remove spacing
 * @return return digits in integer, and if string is blank/null then return 0
 * @author Pooja
 * */

fun String?.extractDigit(): Int {
    if (!this.isNullOrEmpty()) {
        if (this.filter { it.isDigit() && !it.isWhitespace() }.trim().isEmpty()) {
            return 0
        }
        return this.filter { it.isDigit() && !it.isWhitespace() }.trim().toInt() ?: 0
    }
    return 0
}

/**Get ordinal suffix of number*/
fun getOrdinalSuffix(number: Int): String =
    if (number in 11..20) {
        "${number}th"
    } else {
        when (number % 10) {
            1 -> "${number}st"
            2 -> "${number}nd"
            3 -> "${number}rd"
            else -> "${number}th"
        }
    }

/*this?.toDoubleOrNull()?.let {
    "%.2f".format(it)
} ?: this ?: ""*/

fun String?.splitText(split: String): String {
    if (!this.isNullOrEmpty()) {
        return this.split(split).firstOrNull() ?: ""
    }
    return ""
}

fun String?.containsOnlyCharAndSpace(): Boolean {
    val regex = "^[a-zA-Z ]*$".toRegex()
    if (!this.isNullOrEmpty()) {
        return this.matches(regex)
    }
    return false
}

fun String?.getDeeplinkPageName(): String? {
    var url = this
    var deepLinkPageValue: String? = null
    if (url?.contains("&amp") == true) {
        url = url.replace(oldValue = "&amp", newValue = "&", ignoreCase = true)
    }
    url?.let {
        val uri = Uri.parse(it)
        deepLinkPageValue = uri.getQueryParameter("page") ?: ""
    }
    return deepLinkPageValue
}

fun String?.getUrlExtension(): String? {
    var url = this
    var extension: String? = null

    url?.let {
        val urlWithoutQuery = Uri.parse(it).lastPathSegment
        extension = urlWithoutQuery?.substringAfterLast(".", missingDelimiterValue = "")
    }
    return extension
}

fun String?.mask(ignoreMaskDigit: Int = 0): String {
    if (!this.isNullOrEmpty()) {
        return this.replaceRange(
            0,
            this.length - ignoreMaskDigit,
            "*".repeat(this.length - ignoreMaskDigit)
        )
    }
    return ""
}

/**
 * Replacement for Kotlin's deprecated `capitalize()` function.
 */
fun String.capitalized(): String =
    this.replaceFirstChar {
        if (it.isLowerCase()) {
            it.titlecase()
        } else {
            it.toString()
        }
    }

fun String?.isMobileNoStartsWithCorrectDigits(): Boolean {
    val digitsToVerify = arrayOf("9", "8", "7", "6", "5")
    if (!this.isNullOrEmpty()) {
        return digitsToVerify.contains(this.first().toString())
    }
    return false
}
