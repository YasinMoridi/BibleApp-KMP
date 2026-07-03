package com.yasinmoridi.bibleapp

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.yasinmoridi.bibleapp.core.App
import com.yasinmoridi.bibleapp.di.initKoin

fun main() {
    initKoin()
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "BibleApp",
        ) {
            App()
        }
    }
}
