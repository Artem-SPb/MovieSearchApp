package com.artspb.moviesearchapp

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

// Я создаю ViewHolder, который хранит ссылки на View элементы карточки фильма.
// Инфлейт разметки делаю прямо в конструкторе по Best Practices курса.
class MovieViewHolder(parent: ViewGroup) : RecyclerView.ViewHolder(
    LayoutInflater.from(parent.context).inflate(R.layout.item_movie, parent, false)
) {

    private var cover: ImageView = itemView.findViewById(R.id.cover)
    private var title: TextView = itemView.findViewById(R.id.title)
    private var description: TextView = itemView.findViewById(R.id.description)

    fun bind(movie: Movie) {
        // Использую Glide для загрузки картинки по URL.
        // Передаю itemView как контекст, это более безопасно.
        Glide.with(itemView)
            .load(movie.image)
            .centerCrop() // Масштабирую под размер 100x150dp без искажений
            .into(cover)

        title.text = movie.title
        description.text = movie.description
    }
}
