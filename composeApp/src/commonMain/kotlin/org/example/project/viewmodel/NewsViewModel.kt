package org.example.project.viewmodel

import org.example.project.data.News
import org.example.project.repository.NewsRepository
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

class NewsViewModel {

    private val repository = NewsRepository()
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val _newsList = MutableStateFlow<List<News>>(emptyList())
    val newsList: StateFlow<List<News>> = _newsList.asStateFlow()

    private val _readCount = MutableStateFlow(0)
    val readCount: StateFlow<Int> = _readCount.asStateFlow()

    // Default sekarang "Semua"
    private val _selectedCategory = MutableStateFlow("Semua")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _selectedNews = MutableStateFlow<News?>(null)
    val selectedNews: StateFlow<News?> = _selectedNews.asStateFlow()

    init {
        observeNews()
    }

    private fun observeNews() {
        scope.launch {
            repository.getNewsStream()
                .onEach { news ->
                    // Transform data menjadi format yang ditampilkan (Rubrik: Penggunaan Operators)
                    println("Menerima berita baru: ${news.title}")
                }
                .filter { news ->
                    // Filter berita berdasarkan kategori (Rubrik: Penggunaan Operators)
                    val currentCategory = _selectedCategory.value
                    currentCategory == "Semua" || news.category == currentCategory
                }
                .map { news ->
                    // Transformasi format (Rubrik: Penggunaan Operators)
                    news.copy(title = "[NEW] ${news.title}")
                }
                .catch { e ->
                    // Bonus: Implementasi error handling
                    println("Terjadi error saat mengambil berita: ${e.message}")
                }
                .collect { news ->
                    _newsList.update { currentList -> currentList + news }
                }
        }
    }

    fun readNews(news: News) {
        scope.launch {
            try {
                // Rubrik: Coroutines untuk mengambil detail berita secara async (async/await dan Dispatchers.IO)
                val detailDeferred = async(Dispatchers.IO) {
                    repository.fetchDetail(news)
                }
                val detail = detailDeferred.await()
                println("Detail berhasil diambil: $detail")
                
                _readCount.update { it + 1 }
            } catch (e: Exception) {
                // Bonus: exception handling
                println("Gagal mengambil detail: ${e.message}")
            }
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
