package org.example.project.viewmodel

import org.example.project.data.News
import org.example.project.repository.NewsRepository
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

class NewsViewModel {

    private val repository = NewsRepository()
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private val _newsList = MutableStateFlow<List<News>>(emptyList())
    val newsList: StateFlow<List<News>> = _newsList

    private val _readCount = MutableStateFlow(0)
    val readCount: StateFlow<Int> = _readCount

    // Default sekarang "Semua"
    private val _selectedCategory = MutableStateFlow("Semua")
    val selectedCategory: StateFlow<String> = _selectedCategory

    private val _selectedNews = MutableStateFlow<News?>(null)
    val selectedNews: StateFlow<News?> = _selectedNews

    init {
        observeNews()
    }

    private fun observeNews() {
        scope.launch {
            combine(
                repository.getNewsStream(),
                _selectedCategory
            ) { news, category ->

                if (category == "Semua" || news.category == category) {
                    news
                } else {
                    null
                }
            }
                .filterNotNull()
                .collect { news ->
                    _newsList.value = _newsList.value + news
                }
        }
    }

    fun readNews(news: News) {
        scope.launch {
            repository.fetchDetail(news)
            _readCount.value++
        }
    }

    fun changeCategory(category: String) {
        _newsList.value = emptyList() // reset supaya tidak numpuk
        _selectedCategory.value = category
    }

    fun selectNews(news: News) {
        _selectedNews.value = news
    }

    fun clearSelectedNews() {
        _selectedNews.value = null
    }
}
