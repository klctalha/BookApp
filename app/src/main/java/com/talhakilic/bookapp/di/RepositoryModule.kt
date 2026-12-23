package com.talhakilic.bookapp.di

import com.talhakilic.bookapp.data.repository.BookRepositoryImpl
import com.talhakilic.bookapp.domain.repository.BookRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindBookRepository(
        impl : BookRepositoryImpl
    ): BookRepository
}