package com.charnonproject.readingapp.domain

data class Article(
    val id: String,
    val title: String,
    val coverUrl: String,
    val summary: String,
    val author: String,
    val minutes: Int,
    val tags: List<String> = emptyList()
)

data class Category(
    val id: String,
    val name: String,
    val coverUrl: String?
)

data class Book(
    val id: String,
    val title: String,
    val coverUrl: String?,
    val progress: Float = 0f
)

