package com.charnonproject.readingapp.domain

import kotlinx.coroutines.flow.Flow

interface ArticleRepository {
    fun getFeed(): List<Article>
    fun getArticle(id: String): Article?
}

interface CategoryRepository {
    fun getCategories(): List<Category>
}

interface LibraryRepository {
    val libraryFlow: Flow<List<Book>>
    fun toggle(id: String, title: String, cover: String?)
}