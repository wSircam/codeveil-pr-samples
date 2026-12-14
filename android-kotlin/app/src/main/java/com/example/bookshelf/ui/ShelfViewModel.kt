package com.example.bookshelf.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.bookshelf.Book
import com.example.bookshelf.BookRepository
import com.example.bookshelf.settings.ReaderSettings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class ShelfState(val books: List<Book> = emptyList(), val sortByAuthor: Boolean = false)

class ShelfViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = BookRepository()
    private val settings = ReaderSettings(application)

    private val _state = MutableStateFlow(ShelfState())
    val state: StateFlow<ShelfState> = _state

    private val _message = MutableLiveData<String>()
    val message: LiveData<String> = _message

    init {
        viewModelScope.launch {
            settings.sortByAuthor.collect { byAuthor ->
                val books = repository.all()
                _state.value = ShelfState(
                    books = if (byAuthor) books.sortedBy { it.author } else books,
                    sortByAuthor = byAuthor,
                )
            }
        }
    }

    fun toggleSort() {
        viewModelScope.launch {
            settings.setSortByAuthor(!_state.value.sortByAuthor)
            _message.value = "Sorting changed"
        }
    }
}
