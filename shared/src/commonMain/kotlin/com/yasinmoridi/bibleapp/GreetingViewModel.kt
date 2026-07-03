package com.yasinmoridi.bibleapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class GreetingViewModel(private val greeting: Greeting) : ViewModel() {
    private val _greetingState = MutableStateFlow(greeting.greet())
    val greetingState: StateFlow<String> = _greetingState
}
