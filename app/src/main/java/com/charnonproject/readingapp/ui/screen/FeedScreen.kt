package com.charnonproject.readingapp.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.charnonproject.readingapp.data.ArticleRepoMock
import com.charnonproject.readingapp.domain.Article
import com.charnonproject.readingapp.ui.components.ArticleCard
import com.charnonproject.readingapp.ui.navigation.Destination

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedScreen(nav: NavController) {
    val repo = remember { ArticleRepoMock() }
    val feed = remember { repo.getFeed() }

    Column {
        TopAppBar(title = { Text("แนะนำ")})
        Row(Modifier.padding(horizontal = 12.dp, vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            AssistChip(onClick = {}, label = { Text("#อ่านง่าย")})
            AssistChip(onClick = {}, label = { Text("#สาระ")})
            AssistChip(onClick = {}, label = { Text("#สนุก")})
        }
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        LazyColumn(
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(feed) { a: Article ->
                ArticleCard(a, { nav.navigate(Destination.Reader.route(a.id)) })
            }
        }
    }
}