package com.example.bookshelf

import android.app.Application
import timber.log.Timber

class BookshelfApp : Application() {
    override fun onCreate() {
        super.onCreate()
        Timber.plant(Timber.DebugTree())
        Timber.d("Bookshelf started, user token=%s", "FAKE-user-token-1234")
    }
}
