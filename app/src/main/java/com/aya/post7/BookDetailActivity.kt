package com.aya.post7

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import coil.load
import com.aya.post7.databinding.ActivityBookDetailBinding

class BookDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val book = intent.getParcelableExtra<Book>("book")
        if (book != null) {
            binding.detailTitle.text = book.title ?: "N/A"
            binding.detailOriginalTitle.text = book.originalTitle ?: ""
            binding.detailRelease.text = book.releaseDate ?: ""
            binding.detailPages.text = "Pages: ${book.pages ?: 0}"
            binding.detailDesc.text = book.description ?: ""

            binding.detailCover.load(book.cover ?: "") {
                crossfade(true)
            }
        } else {
            finish()
        }
    }
}
