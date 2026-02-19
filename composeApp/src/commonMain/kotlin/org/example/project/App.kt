package org.example.project

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.example.project.viewmodel.NewsViewModel

@Composable
fun App() {

    val viewModel = remember { NewsViewModel() }

    val newsList by viewModel.newsList.collectAsState()
    val readCount by viewModel.readCount.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val selectedNews by viewModel.selectedNews.collectAsState()

    MaterialTheme {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFFE4EC))
                .padding(16.dp)
        ) {

            Text(
                text = "News Feed",
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = "Total berita dibaca: $readCount",
                color = Color(0xFFE91E63)
            )

            Spacer(Modifier.height(16.dp))

            // =========================
            // CATEGORY BUTTONS
            // =========================

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("Semua", "Technology", "Sports").forEach { category ->
                    Button(
                        onClick = { viewModel.changeCategory(category) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor =
                                if (selectedCategory == category)
                                    Color(0xFFE91E63)
                                else
                                    Color.LightGray
                        )
                    ) {
                        Text(category)
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // =========================
            // LIST SCREEN
            // =========================

            LazyColumn {
                items(newsList) { news ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFFFF0F5)
                        )
                    ) {
                        Column(Modifier.padding(16.dp)) {

                            Text(
                                text = "[${news.category}] ${news.title}",
                                style = MaterialTheme.typography.titleMedium
                            )

                            Spacer(Modifier.height(8.dp))

                            Button(
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFE91E63)
                                ),
                                onClick = {
                                    viewModel.readNews(news)
                                    viewModel.selectNews(news)
                                }
                            ) {
                                Text("Baca Detail")
                            }
                        }
                    }
                }
            }
        }

        // =========================
        // POP OUT DETAIL (DIALOG)
        // =========================

        selectedNews?.let { news ->

            AlertDialog(
                onDismissRequest = { viewModel.clearSelectedNews() },

                confirmButton = {
                    Button(
                        onClick = { viewModel.clearSelectedNews() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFE91E63)
                        )
                    ) {
                        Text("Tutup")
                    }
                },

                title = {
                    Text(
                        text = "[${news.category}] ${news.title}",
                        color = Color(0xFFE91E63)
                    )
                },

                text = {
                    Text(news.content)
                },

                containerColor = Color(0xFFFFF0F5)
            )
        }
    }
}
