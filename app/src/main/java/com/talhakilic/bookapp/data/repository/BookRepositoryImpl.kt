package com.talhakilic.bookapp.data.repository

import com.talhakilic.bookapp.data.mapper.toBook
import com.talhakilic.bookapp.data.mapper.toSearch
import com.talhakilic.bookapp.data.remote.BookApi
import com.talhakilic.bookapp.data.remote.dto.BookDto
import com.talhakilic.bookapp.data.remote.dto.SearchBookDto
import com.talhakilic.bookapp.domain.model.Book
import com.talhakilic.bookapp.domain.repository.BookRepository
import com.talhakilic.bookapp.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject


class BookRepositoryImpl @Inject constructor(
    private val api : BookApi
): BookRepository {
    
    override fun getBooks(): Flow<Resource<List<Book>>> = flow{
        emit(Resource.Loading())
        try{
            val response = api.getBook()
            if(response.success){
                emit(Resource.Success(response.toBook()))
            }else{
                emit(Resource.Error("kitap bulunamadı!"))
            }
            
        }catch (e: IOException) {
            emit(Resource.Error("İnternet bağlantısını kontrol et."))
        } catch (e: HttpException) {
            emit(Resource.Error("Sunucu hatası: ${e.code()}"))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Beklenmeyen bir hata oluştu."))
        }
        
    }
    override fun searchBook(query: String) : Flow<Resource<List<Book>>> = flow{
        emit(Resource.Loading())
        try{
            val response = api.search(query)
            if(response.success){
                emit(Resource.Success(response.toSearch()))
            }else{
                emit(Resource.Error("kitap bulunamadı!"))
            }   
        }catch (e: IOException) {
            emit(Resource.Error("İnternet bağlantısını kontrol et."))
        } catch (e: HttpException) {
            emit(Resource.Error("Sunucu hatası: ${e.code()}"))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Beklenmeyen bir hata oluştu."))
        }
    }
}