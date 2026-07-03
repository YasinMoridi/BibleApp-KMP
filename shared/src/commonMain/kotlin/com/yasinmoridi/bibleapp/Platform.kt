package com.yasinmoridi.bibleapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform