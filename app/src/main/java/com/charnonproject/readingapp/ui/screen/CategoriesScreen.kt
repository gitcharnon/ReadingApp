package com.charnonproject.readingapp.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.charnonproject.readingapp.data.CategoryRepoMock
import com.charnonproject.readingapp.domain.Category

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen(nav: NavController) {
    val repo = remember { CategoryRepoMock() }
    val cates = remember { repo.getCategories() }

    Column {
        TopAppBar(title = { Text("หมวดหมู่") })
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 140.dp),
            contentPadding = PaddingValues(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(cates) { c: Category ->
                Card(onClick = {}) {
                    AsyncImage(
                        c.coverUrl, null,
                        modifier = Modifier.clip(RoundedCornerShape(0.dp)).height(100.dp),
                        contentScale = ContentScale.Crop
                    )
                    ListItem(headlineContent = { Text(c.name)})
                }
            }
        }
    }
}