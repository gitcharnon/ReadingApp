package com.charnonproject.readingapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import com.charnonproject.readingapp.R

sealed class Destination(val route: String, val label: String, val icon: @Composable () -> ImageVector) {
    data object Feed : Destination("feed", "Feed",
        { ImageVector.vectorResource(R.drawable.outline_article) })
    data object Categories : Destination("categories", "Categories", { ImageVector.vectorResource(R.drawable.dashboard) })
    data object Library : Destination("library", "Library", { ImageVector.vectorResource(R.drawable.book_ribbon) })
    data object Me : Destination("me", "Me", { ImageVector.vectorResource(R.drawable.face) })
    data object Reader : Destination("reader/{id}", "Reader", { ImageVector.vectorResource(R.drawable.article_person) }) {
        fun route(id: String) = "reader/$id"
    }
}