import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.news.Article
import com.example.news.NewsRepository
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel() {
    private val repository = NewsRepository()
    private val _articles = MutableLiveData<List<Article>>()
    val articles: LiveData<List<Article>> = _articles

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _favoriteArticles = MutableLiveData<List<Article>>()
    val favoriteArticles: LiveData<List<Article>> = _favoriteArticles

    private val favoritesMap = mutableMapOf<String, Article>()

    fun fetchNews() {
        viewModelScope.launch {
            _loading.value = true
            val fetchedArticles = repository.getTopHeadlines()
            fetchedArticles.forEach { article ->
                article.isFavorite = favoritesMap.containsKey(article.url)
            }
            _articles.value = fetchedArticles
            _loading.value = false
        }
    }

    fun toggleFavorite(article: Article) {
        if (article.isFavorite) {
            favoritesMap.remove(article.url)
        } else {
            favoritesMap[article.url] = article
        }
        article.isFavorite = !article.isFavorite
        _articles.value = _articles.value // Trigger update
        _favoriteArticles.value = favoritesMap.values.toList()
    }

    fun getFavorites(): List<Article> {
        return favoritesMap.values.toList()
    }
}
