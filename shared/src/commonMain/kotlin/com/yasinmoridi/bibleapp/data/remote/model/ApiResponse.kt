package com.yasinmoridi.bibleapp.data.remote.model

data class ApiResponse<T>(
    val success: Boolean,
    val message: String?,
    val data: T?
)