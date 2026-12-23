package com.talhakilic.bookapp.presentation.home

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.talhakilic.bookapp.domain.usecase.home.GetBookUseCase
import com.talhakilic.bookapp.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class BookHomeViewModel @Inject constructor(
    private val useCase : GetBookUseCase 
) : ViewModel() {
    
    private val _bookState = mutableStateOf(BookState())
    val bookState : State<BookState> = _bookState
    
    
    private var job : Job? = null
    init{
        getBook()
    }
    fun retry() = getBook()
    private fun getBook(){
        job?.cancel()
        job = useCase().onEach{
            when(it){
                is Resource.Error ->{
                    _bookState.value = _bookState.value.copy(
                        error = it.message ?: "error",
                        isLoading = false
                    )
                }
                is Resource.Success->{
                    _bookState.value = _bookState.value.copy(
                        books = it.data ?: emptyList(),
                        isLoading = false
                    )
                }
                is Resource.Loading->{
                    _bookState.value = _bookState.value.copy(
                        isLoading = true, 
                        error=""
                    )
                }
            }
        }.launchIn(viewModelScope)
    }
}