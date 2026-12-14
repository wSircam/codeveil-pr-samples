package com.example.bookshelf.sync

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.bookshelf.data.BookDao
import com.example.bookshelf.data.BookEntity
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class SyncBooksWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val dao: BookDao,
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val count = inputData.getInt("count", 50)
        val books = (1..count).map { BookEntity(it.toLong(), "Title $it", "Author", 100, false) }
        dao.upsert(books)
        return Result.success()
    }
}
