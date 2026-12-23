package com.talhakilic.bookapp.data.mapper

import android.util.Log
import com.talhakilic.bookapp.data.remote.dto.BookDto
import com.talhakilic.bookapp.data.remote.dto.SearchBookDto
import com.talhakilic.bookapp.domain.model.Book
import com.talhakilic.bookapp.util.Constants.IMAGE_BASE_URL

fun BookDto.toBook() : List<Book>{
    return result.map{result->
        Book(
            title = result.title,
            price= result.fiyat,
            author = result.yazar,
            publishing = result.yayın,
            image = toFullImageUrl(result.image)
        )
    }
   
}

fun SearchBookDto.toSearch() : List<Book>{
    return result.map { result ->
        Book(
            title = result.name,
            price= result.price,
            author = result.author,
            image = toFullImageUrl(result.img),
            publishing = ""
        )
    }
}

private fun toFullImageUrl(raw: String?): String {
    val value = raw?.trim().orEmpty()
    if (value.isBlank()) return ""
    if (value.startsWith("http://") || value.startsWith("https://")) return value

    val cleaned = value
        .removePrefix("...")
        .removeStart("/")
    return "$IMAGE_BASE_URL/$cleaned"
}
private fun String.removeStart(prefix: String): String =
    if (startsWith(prefix)) removePrefix(prefix) else this