package com.charnonproject.readingapp.data

import com.charnonproject.readingapp.domain.Article
import com.charnonproject.readingapp.domain.ArticleRepository
import com.charnonproject.readingapp.domain.Book
import com.charnonproject.readingapp.domain.Category
import com.charnonproject.readingapp.domain.CategoryRepository
import com.charnonproject.readingapp.domain.LibraryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

private val demoCovers = listOf(
    "https://picsum.photos/seed/aa/400/600",
    "https://picsum.photos/seed/bb/400/600",
    "https://picsum.photos/seed/cc/400/600",
    "https://picsum.photos/seed/dd/400/600"
)

class ArticleRepoMock : ArticleRepository {
    
    private val feed = List(30) { i ->
        Article(
            id = "A$i",
            title = "หัวข้อบทความทดสอบ #$i",
            coverUrl = demoCovers[i % demoCovers.size],
            summary = "สรุปสั้นๆ ของบทความนี้เพื่อการทดลอง UI และการอ่าน...",
            author = listOf("Lena","Bo","Chen","Mina")[i % 4],
            minutes = 5 + (i % 10),
            tags = listOf("#ความรู้", "#อ่านง่าย").shuffled(),
        )
    }
    
    override fun getFeed() = feed

    override fun getArticle(id: String) = feed.find { it.id == id }

}

class CategoryRepoMock : CategoryRepository {
    private val cates = listOf(
        Category(
            id = "c1",
            name = "นิยาย",
            coverUrl = "https://picsum.photos/seed/novel/600/400"
        ),
        Category(
            id = "c2",
            name = "ประวัติศาสตร์",
            coverUrl = "https://picsum.photos/seed/history/600/400"
        ),
        Category(
            id = "c3",
            name = "การ์ตูน",
            coverUrl = "https://picsum.photos/seed/comic/600/400"
        ),
        Category(
            id = "c4",
            name = "จิตวิทยา",
            coverUrl = "https://picsum.photos/seed/psy/600/400"
        ),
        Category(
            id = "c5",
            name = "วัยรุ่น",
            coverUrl = "https://picsum.photos/seed/teen/600/400"
        ),
        Category(
            id = "c6",
            name = "คลาสสิค",
            coverUrl = "https://picsum.photos/seed/classic/600/400"
        )

    )

    override fun getCategories() = cates
}

class LibraryRepoMem : LibraryRepository {
    private val _flow = MutableStateFlow<List<Book>>(emptyList())
    override  val libraryFlow = _flow.asStateFlow()

    override fun toggle(id: String, title: String, cover: String?) {
        val cur = _flow.value.toMutableList()
        val idx = cur.indexOfFirst { it.id == id }
        if (idx >= 0) cur.removeAt(idx)
        else cur.add(Book(id, title, cover))
        _flow.value = cur
    }

}