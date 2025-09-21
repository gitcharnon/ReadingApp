package com.charnonproject.readingapp.ui.screen

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.charnonproject.readingapp.data.ArticleRepoMock

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReaderScreen(nav: NavController) {
    val id = nav.currentBackStackEntry?.arguments?.getString("id") ?: return
    val repo = remember { ArticleRepoMock() }
    val article = remember(id) { repo.getArticle(id)  }

    val reqNotif = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { }

    Column {
        TopAppBar(
            title = { Text(article?.title ?: "") },
            actions = {
                TextButton(onClick = {
                    article?.let {
                        LibraryHolder.repo.toggle(it.id, it.title, it.coverUrl)
                    }
                }) { Text("เพิ่มเข้าชั้น") }
            }
        )
        if (article == null) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("ไม่พบบทความ")
            }
        } else {
            Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("60 分钟", style = MaterialTheme.typography.labelLarge)
                Button(onClick = {
                    reqNotif.launch(Manifest.permission.POST_NOTIFICATIONS)
                }) { Text("ขอแจ้งเตือน") }
            }
            AsyncImage(article.coverUrl, null, modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
            )
            Text(
                text = ( "\n" + article.summary + "\n\n").repeat(8),
                modifier = Modifier
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            )
        }
    }
}