package com.example.ebookreader.ui.navigation

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.ebookreader.ui.library.LibraryScreen
import com.example.ebookreader.ui.model.Book
import com.example.ebookreader.ui.model.ReaderSettings
import com.example.ebookreader.ui.model.initialSampleBooks
import com.example.ebookreader.ui.model.sampleCoverPalette
import com.example.ebookreader.ui.reader.ReaderScreen
import com.example.ebookreader.ui.theme.ReaderThemeMode

@Composable
fun AppNavGraph() {
    val systemDark = isSystemInDarkTheme()
    var books by remember { mutableStateOf(initialSampleBooks) }
    var nextBookId by remember { mutableLongStateOf(5L) }
    var activeBookId by remember { mutableStateOf<Long?>(null) }
    var readerSettings by remember {
        mutableStateOf(
            ReaderSettings(
                themeMode = if (systemDark) ReaderThemeMode.DARK else ReaderThemeMode.LIGHT
            )
        )
    }

    val activeBook = books.find { it.id == activeBookId }

    if (activeBook == null) {
        LibraryScreen(
            books = books,
            onAddBook = {
                val id = nextBookId++
                val newBook = Book(
                    id = id,
                    title = "Sách EPUB mẫu #$id",
                    author = "Tác giả mẫu",
                    coverColor = sampleCoverPalette[(id % sampleCoverPalette.size).toInt()]
                )
                books = listOf(newBook) + books
            },
            onOpenBook = { bookId -> activeBookId = bookId },
            onDeleteBook = { bookId -> books = books.filterNot { it.id == bookId } }
        )
    } else {
        ReaderScreen(
            book = activeBook,
            settings = readerSettings,
            onUpdateSettings = { readerSettings = it },
            onUpdatePosition = { chapterIndex, pageIndex ->
                books = books.map { b ->
                    if (b.id == activeBook.id) {
                        b.copy(currentChapter = chapterIndex, currentPage = pageIndex)
                    } else {
                        b
                    }
                }
            },
            onBack = { activeBookId = null }
        )
    }
}
