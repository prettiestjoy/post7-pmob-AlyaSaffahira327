package com.aya.post7

data class BookResponse(
    val status: String,
    val message: String,
    val pages: Pages,
    val data: List<Book>
)
