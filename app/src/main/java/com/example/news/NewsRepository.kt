//package com.example.news
//
//import androidx.activity.result.launch
//import androidx.lifecycle.viewModelScope
//import android.util.Log
//
//class NewsRepository {
//    private val apiService = NewsApiService.create()
//    private val API_KEY = "d6ffbc83c9bf43cea0a5e31561170ad4" // Replace with your NewsAPI key
//
//    suspend fun getTopHeadlines(): List<Article> {
//        return try {
//            val response = apiService.getTopHeadlines(apiKey = API_KEY)
//            if (response.isSuccessful) {
//                response.body()?.articles ?: emptyList()
////
//            } else {
//                emptyList()
//            }
//        } catch (e: Exception) {
//            emptyList()
//        }
//    }
//}

package com.example.news

import android.util.Log

class NewsRepository {
    private val apiService = NewsApiService.create()
    private val API_KEY = "d6ffbc83c9bf43cea0a5e31561170ad4"

    suspend fun getTopHeadlines(): List<Article> {
        Log.d("NewsRepository", "========== API CALL STARTED ==========")
        Log.d("NewsRepository", "API Key: ${API_KEY.take(10)}...") // Show first 10 chars only

        return try {
            Log.d("NewsRepository", "Making API request...")
            val response = apiService.getTopHeadlines(apiKey = API_KEY)

            Log.d("NewsRepository", "Response received!")
            Log.d("NewsRepository", "Response Code: ${response.code()}")
            Log.d("NewsRepository", "Response Message: ${response.message()}")
            Log.d("NewsRepository", "Is Successful: ${response.isSuccessful}")

            if (response.isSuccessful) {
                val newsResponse = response.body()
                Log.d("NewsRepository", "Response Body: $newsResponse")

                if (newsResponse != null) {
                    Log.d("NewsRepository", "Status: ${newsResponse.status}")
                    Log.d("NewsRepository", "Total Results: ${newsResponse.totalResults}")
                    Log.d("NewsRepository", "Articles Count: ${newsResponse.articles.size}")

                    // Log first article details
                    if (newsResponse.articles.isNotEmpty()) {
                        val firstArticle = newsResponse.articles[0]
                        Log.d("NewsRepository", "First Article Title: ${firstArticle.title}")
                        Log.d("NewsRepository", "First Article Source: ${firstArticle.source.name}")
                    }

                    Log.d("NewsRepository", "========== API CALL SUCCESS ==========")
                    return newsResponse.articles
                } else {
                    Log.e("NewsRepository", "Response body is NULL!")
                    Log.e("NewsRepository", "========== API CALL FAILED (NULL BODY) ==========")
                    return emptyList()
                }
            } else {
                // Log error details
                Log.e("NewsRepository", "API Error - Code: ${response.code()}")
                Log.e("NewsRepository", "API Error - Message: ${response.message()}")

                val errorBody = response.errorBody()?.string()
                Log.e("NewsRepository", "Error Body: $errorBody")

                when (response.code()) {
                    401 -> Log.e("NewsRepository", "ERROR: Invalid API Key!")
                    429 -> Log.e("NewsRepository", "ERROR: Rate limit exceeded!")
                    426 -> Log.e("NewsRepository", "ERROR: Upgrade required!")
                    500 -> Log.e("NewsRepository", "ERROR: Server error!")
                    else -> Log.e("NewsRepository", "ERROR: Unknown error")
                }

                Log.e("NewsRepository", "========== API CALL FAILED ==========")
                return emptyList()
            }
        } catch (e: Exception) {
            Log.e("NewsRepository", "========== EXCEPTION OCCURRED ==========")
            Log.e("NewsRepository", "Exception Type: ${e::class.java.simpleName}")
            Log.e("NewsRepository", "Exception Message: ${e.message}")
            Log.e("NewsRepository", "Stack Trace:")
            e.printStackTrace()
            Log.e("NewsRepository", "========== API CALL EXCEPTION ==========")
            return emptyList()
        }
    }
}