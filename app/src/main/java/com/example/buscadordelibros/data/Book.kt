package com.example.buscadordelibros.data

data class Book(
    val id: String,
    val title: String,
    val authors: List<String>,
    val description: String?,
    val publishedDate: String?,
    val pageCount: Int?,
    val categories: List<String>?,
    val imageUrl: String?,
    val isFavorite: Boolean = false
)

data class BookSearchResponse(
    val items: List<BookItem>?,
    val totalItems: Int
)

data class BookItem(
    val id: String,
    val volumeInfo: VolumeInfo
)

data class VolumeInfo(
    val title: String,
    val authors: List<String>?,
    val description: String?,
    val publishedDate: String?,
    val pageCount: Int?,
    val categories: List<String>?,
    val imageLinks: ImageLinks?
)

data class ImageLinks(
    val thumbnail: String?
)
