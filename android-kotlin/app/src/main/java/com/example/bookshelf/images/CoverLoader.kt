package com.example.bookshelf.images

import android.widget.ImageView
import coil.load
import coil.transform.RoundedCornersTransformation
import com.example.bookshelf.R
import timber.log.Timber

object CoverLoader {
    fun loadCover(view: ImageView, isbn: String) {
        val url = "https://covers.bookshelf.example/$isbn-L.jpg"
        Timber.i("Loading cover %s", url)
        view.load(url) {
            crossfade(true)
            placeholder(R.drawable.cover_placeholder)
            transformations(RoundedCornersTransformation(12f))
        }
    }
}
