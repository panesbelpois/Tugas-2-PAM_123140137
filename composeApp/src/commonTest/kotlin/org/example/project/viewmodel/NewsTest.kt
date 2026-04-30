package org.example.project.viewmodel

import org.example.project.data.News
import org.example.project.repository.NewsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class NewsTest {

    private val testDispatcher = StandardTestDispatcher()

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `test NewsRepository getNewsStream emits data correctly`() = runTest {
        val repository = NewsRepository()
        
        // Ambil elemen pertama dari flow
        val news = repository.getNewsStream().first()
        
        assertEquals(1, news.id)
        assertTrue(news.title.contains("1"))
        assertTrue(news.category in listOf("Technology", "Sports"))
    }
    
    @Test
    fun `test NewsRepository fetchDetail executes correctly`() = runTest {
        val repository = NewsRepository()
        val news = News(1, "Test", "Technology", "Content")
        
        val detail = repository.fetchDetail(news)
        
        assertEquals("DETAIL LENGKAP: Content", detail)
    }

    @Test
    fun `test NewsViewModel updates readCount correctly`() = runTest {
        val viewModel = NewsViewModel()
        val news = News(1, "Test", "Technology", "Content")
        
        assertEquals(0, viewModel.readCount.value)
        
        viewModel.readNews(news)
        
        // Majukan waktu eksekusi agar coroutine async/await selesai
        testDispatcher.scheduler.advanceUntilIdle()
        
        assertEquals(1, viewModel.readCount.value)
    }
}
