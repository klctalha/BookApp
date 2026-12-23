package com.talhakilic.bookapp.data.remote

import com.talhakilic.bookapp.data.remote.dto.BookDto
import com.talhakilic.bookapp.data.remote.dto.SearchBookDto
import com.talhakilic.bookapp.util.Constants
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface BookApi {
    @GET("book/newBook")
    suspend fun getBook(
        @Header("content_type") type: String = Constants.CONTENT_TYPE,
        @Header("authorization") auth:String = Constants.API_KEY
    ): BookDto
    
    
    @GET("book/search")
    suspend fun search(
        @Query("query") query:String,
        @Header("content_type") type:String = Constants.CONTENT_TYPE,
        @Header("authorization") auth:String = Constants.API_KEY
    ): SearchBookDto
}

