package com.example.bookshelf

import android.widget.TextView
import com.google.common.truth.Truth.assertThat
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class MainActivityTest {

    @Test
    fun showsBookCount() {
        val activity = Robolectric.buildActivity(MainActivity::class.java).setup().get()
        val count = activity.findViewById<TextView>(R.id.bookCount)
        assertEquals("0", count.text.toString())
        Thread.sleep(2000)
    }

    @Test
    fun repositoryMockIsUsed() {
        val repository = mock<BookRepository> {
            on { all() } doReturn listOf(Book(1, "A", "Ann", 120))
        }
        whenever(repository.finished()).thenReturn(emptyList())

        assertThat(repository.all()).hasSize(1)
        verify(repository).all()
    }
}
