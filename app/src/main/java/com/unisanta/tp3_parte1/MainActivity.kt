package com.unisanta.tp3_parte1

import android.os.Bundle
import android.widget.EditText
import android.widget.LinearLayout
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var movieAdapter: FilmeAdapter
    private val movieList = mutableListOf<Filme>()
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerViewMovies)
        val fab: FloatingActionButton = findViewById(R.id.fabAddMovie)

        setupRecyclerView()

        fab.setOnClickListener {
            showAddMovieDialog()
        }
    }

    private fun setupRecyclerView() {
        movieAdapter = FilmeAdapter(movieList)
        recyclerView.adapter = movieAdapter
        recyclerView.layoutManager = LinearLayoutManager(this)
    }


    private fun showAddMovieDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Adicionar Novo Filme")

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(40, 20, 40, 20)

        val titleInput = EditText(this)
        titleInput.hint = "Título do Filme"
        layout.addView(titleInput)

        val directorInput = EditText(this)
        directorInput.hint = "Nome do Diretor"
        layout.addView(directorInput)

        builder.setView(layout)

        builder.setPositiveButton("Adicionar") { _, _ ->
            val titulo = titleInput.text.toString().trim()
            val autor = directorInput.text.toString().trim()

            if (titulo.isNotEmpty() && autor.isNotEmpty()) {
                val newMovie = Filme(titulo, autor)
                movieAdapter.addMovie(newMovie)

                recyclerView.scrollToPosition(movieAdapter.itemCount - 1)
            }
        }
        builder.setNegativeButton("Cancelar", null)

        val dialog = builder.create()
        dialog.show()
    }
}