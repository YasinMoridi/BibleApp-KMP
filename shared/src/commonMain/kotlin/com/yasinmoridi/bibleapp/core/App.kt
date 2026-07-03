package com.yasinmoridi.bibleapp.core

import com.yasinmoridi.bibleapp.presentation.core.theme.BibleTheme
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.yasinmoridi.bibleapp.presentation.core.navigation.SetUpNavGraph

@Composable
fun App() {
    BibleTheme {
        val navController = rememberNavController()
        SetUpNavGraph(navController)
    }
}

