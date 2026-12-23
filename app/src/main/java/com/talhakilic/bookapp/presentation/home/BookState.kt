package com.talhakilic.bookapp.presentation.home

import com.talhakilic.bookapp.domain.model.Book

data class BookState(
    val isLoading : Boolean = false,
    val books : List<Book> = emptyList(),
    val error : String = ""
)
