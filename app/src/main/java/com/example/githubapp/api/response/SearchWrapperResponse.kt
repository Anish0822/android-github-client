package com.example.githubapp.api.response

data class SearchWrapperResponse<T>(
    val items: List<T>
)