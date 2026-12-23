package com.talhakilic.bookapp.domain.repository

import com.talhakilic.bookapp.data.remote.dto.BookDto
import com.talhakilic.bookapp.data.remote.dto.SearchBookDto
import com.talhakilic.bookapp.domain.model.Book
import com.talhakilic.bookapp.util.Resource
import kotlinx.coroutines.flow.Flow


interface BookRepository {
    fun getBooks() : Flow<Resource<List<Book>>>
    fun searchBook(query : String) : Flow<Resource<List<Book>>>
}