package com.example.news

import NewsViewModel
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class NewsListActivity : AppCompatActivity() {
    private lateinit var viewModel: NewsViewModel
    private lateinit var adapter: NewsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_news_list)

        viewModel = ViewModelProvider(this)[NewsViewModel::class.java]
        setupRecyclerView()
        observeViewModel()
        viewModel.fetchNews()
    }

    private fun setupRecyclerView() {
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        adapter = NewsAdapter { article ->
            val intent = Intent(this, NewsDetailActivity::class.java).apply {
                putExtra("ARTICLE_TITLE", article.title)
                putExtra("ARTICLE_DESCRIPTION", article.description)
                putExtra("ARTICLE_CONTENT", article.content)
                putExtra("ARTICLE_IMAGE", article.urlToImage)
                putExtra("ARTICLE_URL", article.url)
                putExtra("ARTICLE_SOURCE", article.source.name)
                putExtra("ARTICLE_DATE", article.publishedAt)
                putExtra("ARTICLE_FAVORITE", article.isFavorite)
            }
            startActivity(intent)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun observeViewModel() {
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)

        viewModel.articles.observe(this) { articles ->
            adapter.submitList(articles)
        }

        viewModel.loading.observe(this) { isLoading ->
            progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
    }
}