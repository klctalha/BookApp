package com.talhakilic.bookapp.data.remote.dto

data class SearchBookDto(
    val result: List<SearchResult>,
    val success: Boolean
)