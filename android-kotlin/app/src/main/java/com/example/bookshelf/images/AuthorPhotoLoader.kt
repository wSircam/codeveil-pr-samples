package com.example.bookshelf.images

import android.widget.ImageView
import com.squareup.picasso.Callback
import com.squareup.picasso.Picasso
import timber.log.Timber

class AuthorPhotoLoader {
    fun load(view: ImageView, authorId: Long) {
        Picasso.get()
            .load("https://photos.bookshelf.example/authors/$authorId.png")
            .resize(240, 240)
            .centerCrop()
            .into(view, object : Callback {
                override fun onSuccess() {}

                override fun onError(e: Exception) {}
            })
        Timber.v("Requested author photo %d", authorId)
    }
}
