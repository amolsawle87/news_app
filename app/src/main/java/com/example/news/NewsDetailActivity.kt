//package com.example.news
//
//import NewsViewModel
//import android.os.Bundle
//import android.view.View
//import androidx.appcompat.app.AppCompatActivity
//import androidx.lifecycle.ViewModelProvider
//import com.bumptech.glide.Glide
//import com.example.news.databinding.ActivityNewsDetailBinding
//
//
//class NewsDetailActivity : AppCompatActivity() {
//    private lateinit var binding: ActivityNewsDetailBinding
//    private lateinit var viewModel: NewsViewModel
//    private var isFavorite = false
//    private lateinit var articleUrl: String
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        binding = ActivityNewsDetailBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//        viewModel = ViewModelProvider(this)[NewsViewModel::class.java]
//
//        setupUI()
//    }
//
//    private fun setupUI() {
//        val title = intent.getStringExtra("ARTICLE_TITLE") ?: ""
//        val description = intent.getStringExtra("ARTICLE_DESCRIPTION") ?: ""
//        val content = intent.getStringExtra("ARTICLE_CONTENT") ?: ""
//        val imageUrl = intent.getStringExtra("ARTICLE_IMAGE")
//        val source = intent.getStringExtra("ARTICLE_SOURCE") ?: ""
//        val date = intent.getStringExtra("ARTICLE_DATE") ?: ""
//        isFavorite = intent.getBooleanExtra("ARTICLE_FAVORITE", false)
//        articleUrl = intent.getStringExtra("ARTICLE_URL") ?: ""
//
//        binding.tvTitle.text = title
//        binding.tvSource.text = source
//        binding.tvDate.text = date.take(10)
//        binding.tvDescription.text = description
//        binding.tvContent.text = content ?: description
//
//        if (!imageUrl.isNullOrEmpty()) {
//            Glide.with(this)
//                .load(imageUrl)
//                .into(binding.ivArticle)
//        } else {
//            binding.ivArticle.visibility = View.GONE
//        }
//
//        updateFavoriteButton()
//
//        binding.btnFavorite.setOnClickListener {
//            isFavorite = !isFavorite
//            updateFavoriteButton()
//        }
//
//        binding.btnBack.setOnClickListener {
//            finish()
//        }
//    }
//
//    private fun updateFavoriteButton() {
//        binding.btnFavorite.text = if (isFavorite) "★ Favorited" else "☆ Add to Favorites"
//    }
//}

package com.example.news

import NewsViewModel
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.example.news.databinding.ActivityNewsDetailBinding

class NewsDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNewsDetailBinding  // ← No question mark!
    private lateinit var viewModel: NewsViewModel  // ← No question mark!
    private var isFavorite = false
    private lateinit var articleUrl: String  // ← No question mark!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNewsDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[NewsViewModel::class.java]

        setupUI()
    }

    private fun setupUI() {
        val title = intent.getStringExtra("ARTICLE_TITLE") ?: ""
        val description = intent.getStringExtra("ARTICLE_DESCRIPTION") ?: ""
        val content = intent.getStringExtra("ARTICLE_CONTENT") ?: ""
        val imageUrl = intent.getStringExtra("ARTICLE_IMAGE")
        val source = intent.getStringExtra("ARTICLE_SOURCE") ?: ""
        val date = intent.getStringExtra("ARTICLE_DATE") ?: ""
        isFavorite = intent.getBooleanExtra("ARTICLE_FAVORITE", false)
        articleUrl = intent.getStringExtra("ARTICLE_URL") ?: ""

        binding.tvTitle.text = title
        binding.tvSource.text = source
        binding.tvDate.text = date.take(10)
        binding.tvDescription.text = description
        binding.tvContent.text = content ?: description

        if (!imageUrl.isNullOrEmpty()) {
            Glide.with(this)
                .load(imageUrl)
                .into(binding.ivArticle)
        } else {
            binding.ivArticle.visibility = View.GONE
        }

        updateFavoriteButton()

        binding.btnFavorite.setOnClickListener {
            isFavorite = !isFavorite
            updateFavoriteButton()
        }

        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    private fun updateFavoriteButton() {
        binding.btnFavorite.text = if (isFavorite) "★ Favorited" else "☆ Add to Favorites"
    }
}