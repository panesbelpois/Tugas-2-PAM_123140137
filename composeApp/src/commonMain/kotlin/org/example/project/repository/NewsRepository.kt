package org.example.project.repository

import org.example.project.data.News
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class NewsRepository {

    private val categories = listOf("Technology", "Sports")

    fun getNewsStream(): Flow<News> = flow {
        var idCounter = 1

        while (true) {
            delay(2000)

            val category = categories.random()

            val news = News(
                id = idCounter,
                title = "Breaking News $idCounter",
                category = category,
                content = "Detail berita kategori $category"
            )

            idCounter++

            emit(news)
        }
    }

    suspend fun fetchDetail(news: News): String {
        delay(1000)
        return "DETAIL LENGKAP: ${news.content}"
    }
}