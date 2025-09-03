package com.unisanta.tp3_parte1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class FilmeAdapter(private val filmes: MutableList<Filme>) :
    RecyclerView.Adapter<FilmeAdapter.MovieViewHolder>() {

    class MovieViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val titleTextView: TextView = itemView.findViewById(R.id.textViewTitle)
        private val directorTextView: TextView = itemView.findViewById(R.id.textViewDirector)

        fun bind(movie: Filme) {
            titleTextView.text = movie.titulo
            directorTextView.text = movie.diretor
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_movie, parent, false)
        return MovieViewHolder(view)
    }

    override fun getItemCount(): Int = filmes.size

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        val movie = filmes[position]
        holder.bind(movie)
    }

    fun addMovie(movie: Filme) {
        filmes.add(movie)
        notifyItemInserted(filmes.size - 1)
    }
}