package com.aya.post7

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.aya.post7.databinding.ItemBookBinding

class BookAdapter(
    private val list: List<Book>
) : RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    inner class BookViewHolder(val binding: ItemBookBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val binding = ItemBookBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BookViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = list[position]

        holder.binding.tvTitle.text = book.title ?: "N/A"
        holder.binding.tvOriginalTitle.text = book.originalTitle ?: "N/A"
        holder.binding.tvAuthor.text = book.releaseDate ?: "N/A"
        holder.binding.ivCover.load(book.cover ?: "") {
            crossfade(true)
            placeholder(android.R.color.darker_gray)
            error(android.R.color.darker_gray)
        }

        holder.binding.root.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, BookDetailActivity::class.java)
            intent.putExtra("book", book)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = list.size
}
