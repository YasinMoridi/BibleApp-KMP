package com.yasinmoridi.bibleapp.core

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.yasinmoridi.bibleapp.presentation.core.navigation.SetUpNavGraph

@Composable
fun App() {
    MaterialTheme {
        val navController = rememberNavController()
        SetUpNavGraph(navController)
    }
}
