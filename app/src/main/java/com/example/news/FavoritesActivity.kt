package com.example.news

import NewsViewModel
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class FavoritesActivity : AppCompatActivity() {
    private lateinit var viewModel: NewsViewModel
    private lateinit var adapter: NewsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favorites)

        viewModel = ViewModelProvider(this)[NewsViewModel::class.java]
        setupRecyclerView()
        setupButtons()
//        loadFavorites()
        viewModel.getFavorites()
    }

    private fun setupButtons() {
        val btnBack = findViewById<MaterialButton>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewFavorites)
        val tvEmpty = findViewById<TextView>(R.id.tvEmpty)

        adapter = NewsAdapter { article ->
            val intent = Intent(this, NewsDetailActivity::class.java).apply {
                putExtra("ARTICLE_TITLE", article.title)
                putExtra("ARTICLE_DESCRIPTION", article.description)
                putExtra("ARTICLE_CONTENT", article.content)
                putExtra("ARTICLE_IMAGE", article.urlToImage)
                putExtra("ARTICLE_URL", article.url)
                putExtra("ARTICLE_SOURCE", article.source.name)
                putExtra("ARTICLE_DATE", article.publishedAt)
                putExtra("ARTICLE_AUTHOR", article.author)
                putExtra("ARTICLE_FAVORITE", article.isFavorite)
            }
            startActivity(intent)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        viewModel.favoriteArticles.observe(this) { favorites ->
            if (favorites.isEmpty()) {
                tvEmpty.visibility = View.VISIBLE
                recyclerView.visibility = View.GONE
            } else {
                tvEmpty.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE
                adapter.submitList(favorites)
            }
        }
    }

//    private fun loadFavorites() {
//        val favorites = viewModel.getFavorites()
//        viewModel.favoriteArticles.value = favorites
//    }

    override fun onResume() {
        super.onResume()
//        loadFavorites()
        viewModel.getFavorites()
    }
}