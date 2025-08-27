package com.example.buscadordelibros.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.buscadordelibros.data.Book
import com.example.buscadordelibros.network.GoogleBooksApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class BookViewModel : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _books = MutableStateFlow<List<Book>>(emptyList())
    val books: StateFlow<List<Book>> = _books.asStateFlow()

    private val _favoriteBooks = MutableStateFlow<List<Book>>(emptyList())
    val favoriteBooks: StateFlow<List<Book>> = _favoriteBooks.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    private fun fixImageUrl(url: String?): String? {
        return url?.let { 
            if (it.startsWith("http://")) {
                it.replace("http://", "https://")
            } else {
                it
            }
        }
    }

    fun searchBooks() {
        val query = _searchQuery.value.trim()
        if (query.isEmpty()) return

        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                
                Log.d("BookViewModel", "Iniciando búsqueda para: $query")
                Log.d("BookViewModel", "URL base: https://www.googleapis.com/books/v1/volumes")
                Log.d("BookViewModel", "API Key: Aqui va tu api key")
                
                val apiService = GoogleBooksApi.create()
                val response = apiService.searchBooks(query)
                
                Log.d("BookViewModel", "Respuesta recibida: ${response.totalItems} libros encontrados")
                
                val books = response.items?.map { bookItem ->
                    val originalImageUrl = bookItem.volumeInfo.imageLinks?.thumbnail
                    val fixedImageUrl = fixImageUrl(originalImageUrl)
                    
                    Log.d("BookViewModel", "Libro: ${bookItem.volumeInfo.title}")
                    Log.d("BookViewModel", "URL original: $originalImageUrl")
                    Log.d("BookViewModel", "URL corregida: $fixedImageUrl")
                    
                    Book(
                        id = bookItem.id,
                        title = bookItem.volumeInfo.title,
                        authors = bookItem.volumeInfo.authors ?: emptyList(),
                        description = bookItem.volumeInfo.description,
                        publishedDate = bookItem.volumeInfo.publishedDate,
                        pageCount = bookItem.volumeInfo.pageCount,
                        categories = bookItem.volumeInfo.categories,
                        imageUrl = fixedImageUrl
                    )
                } ?: emptyList()
                
                Log.d("BookViewModel", "Libros procesados: ${books.size}")
                _books.value = books
                
            } catch (e: Exception) {
                Log.e("BookViewModel", "Error en la búsqueda", e)
                _error.value = "Error al buscar libros: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun toggleFavorite(book: Book) {
        val currentFavorites = _favoriteBooks.value.toMutableList()
        val bookIndex = currentFavorites.indexOfFirst { it.id == book.id }
        
        if (bookIndex != -1) {
            currentFavorites.removeAt(bookIndex)
        } else {
            currentFavorites.add(book.copy(isFavorite = true))
        }
        
        _favoriteBooks.value = currentFavorites
        
        // Actualizar la lista de búsqueda si el libro está ahí
        _books.value = _books.value.map { 
            if (it.id == book.id) it.copy(isFavorite = !it.isFavorite) else it 
        }
    }

    fun clearError() {
        _error.value = null
    }
}
