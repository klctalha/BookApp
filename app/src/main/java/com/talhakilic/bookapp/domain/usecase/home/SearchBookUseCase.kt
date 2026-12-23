package com.talhakilic.bookapp.domain.usecase.home

import com.talhakilic.bookapp.data.repository.BookRepositoryImpl
import com.talhakilic.bookapp.domain.model.Book
import com.talhakilic.bookapp.domain.repository.BookRepository
import com.talhakilic.bookapp.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class SearchBookUseCase @Inject constructor(
    private val repo : BookRepository
) {
    operator fun invoke(query : String) : Flow<Resource<List<Book>>> {
        val trimmed = query.trim()
        if(trimmed.isEmpty()){
            return flowOf(Resource.Success(emptyList()))
        }
        return repo.searchBook(trimmed)
    }
}