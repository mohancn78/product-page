package com.hmcl.product

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform