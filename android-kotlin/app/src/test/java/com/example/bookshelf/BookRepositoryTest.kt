package com.example.bookshelf

import com.google.common.truth.Truth.assertThat
import org.junit.Before
import org.junit.Test

class BookRepositoryTest {
    private lateinit var repository: BookRepository

    @Before
    fun setUp() {
        repository = BookRepository()
    }

    @Test
    fun finishedReturnsOnlyFinishedBooks() {
        repository.add(Book(1, "A", "Ann", 120, isFinished = true))
        repository.add(Book(2, "B", "Bob", 80))

        assertThat(repository.finished()).hasSize(1)
        assertThat(repository.finished().first().title).isEqualTo("A")
    }

    @Test
    fun byAuthorIgnoresCase() {
        repository.add(Book(1, "A", "Ann", 120))
        assertThat(repository.byAuthor("ANN")).isNotEmpty()
    }
}
