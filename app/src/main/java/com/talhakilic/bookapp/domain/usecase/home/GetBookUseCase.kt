package com.talhakilic.bookapp.domain.usecase.home

import com.talhakilic.bookapp.domain.model.Book
import com.talhakilic.bookapp.domain.repository.BookRepository
import com.talhakilic.bookapp.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetBookUseCase @Inject constructor(
    private val repo : BookRepository
) {
    operator fun invoke(): Flow<Resource<List<Book>>>{
    return repo.getBooks()
    }
}