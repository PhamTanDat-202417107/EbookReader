package com.example.ebookreader.ui.reader

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ebookreader.ui.model.Book
import com.example.ebookreader.ui.model.ReaderSettings
import com.example.ebookreader.ui.theme.AppIcons
import com.example.ebookreader.ui.theme.readerColorsFor

@Composable
fun ReaderScreen(
    book: Book,
    settings: ReaderSettings,
    onUpdateSettings: (ReaderSettings) -> Unit,
    onUpdatePosition: (chapterIndex: Int, pageIndex: Int) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    var controlsVisible by remember { mutableStateOf(false) }
    var showTocSheet by remember { mutableStateOf(false) }
    var showSettingsSheet by remember { mutableStateOf(false) }

    val colors = readerColorsFor(settings.themeMode)
    val chapter = book.chapters.getOrNull(book.currentChapter) ?: book.chapters.first()
    val pageText = chapter.pages.getOrNull(book.currentPage) ?: chapter.pages.first()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
    ) {
        // Nội dung trang đọc
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.statusBars)
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 28.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = chapter.title.uppercase(),
                fontSize = 11.sp,
                letterSpacing = 1.sp,
                color = colors.text.copy(alpha = 0.5f)
            )
            Spacer(modifier = Modifier.height(18.dp))
            Text(
                text = pageText,
                fontSize = settings.fontSizeSp.sp,
                lineHeight = (settings.fontSizeSp * settings.lineHeight.multiplier).sp,
                fontFamily = if (settings.isSerif) FontFamily.Serif else FontFamily.SansSerif,
                color = colors.text
            )
        }

        // Vùng chạm tàng hình: Trái (lùi trang) | Giữa (bật/tắt thanh) | Phải (tới trang)
        Row(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() }
                    ) {
                        if (book.currentPage > 0) {
                            onUpdatePosition(book.currentChapter, book.currentPage - 1)
                        } else if (book.currentChapter > 0) {
                            val prevChapter = book.currentChapter - 1
                            val lastPage = book.chapters[prevChapter].pages.lastIndex
                            onUpdatePosition(prevChapter, lastPage)
                        }
                    }
            )
            Box(
                modifier = Modifier
                    .weight(2f)
                    .fillMaxHeight()
                    .clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() }
                    ) {
                        controlsVisible = !controlsVisible
                    }
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() }
                    ) {
                        if (book.currentPage + 1 < chapter.pages.size) {
                            onUpdatePosition(book.currentChapter, book.currentPage + 1)
                        } else if (book.currentChapter + 1 < book.chapters.size) {
                            onUpdatePosition(book.currentChapter + 1, 0)
                        }
                    }
            )
        }

        // Thanh điều khiển trên
        AnimatedVisibility(
            visible = controlsVisible,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.align(Alignment.TopCenter)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.bar)
                    .statusBarsPadding()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .padding(horizontal = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = AppIcons.ArrowBack,
                            contentDescription = "Quay lại",
                            tint = colors.text
                        )
                    }
                    Text(
                        text = book.title,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = colors.text,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = { showTocSheet = true }) {
                        Icon(
                            imageVector = AppIcons.TocList,
                            contentDescription = "Mục lục",
                            tint = colors.text
                        )
                    }
                    TextButton(onClick = { showSettingsSheet = true }) {
                        Text(
                            text = "Aa",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = colors.text
                        )
                    }
                }
                HorizontalDivider(color = colors.divider)
            }
        }

        // Thanh điều khiển dưới
        AnimatedVisibility(
            visible = controlsVisible,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.bar)
                    .navigationBarsPadding()
            ) {
                HorizontalDivider(color = colors.divider)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(42.dp)
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = chapter.title,
                        fontSize = 12.sp,
                        color = colors.text.copy(alpha = 0.75f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "${book.progressPercent()}%",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = colors.text
                    )
                }
            }
        }
    }

    if (showTocSheet) {
        TocSheet(
            chapters = book.chapters,
            currentChapterIndex = book.currentChapter,
            colors = colors,
            onSelectChapter = { idx ->
                onUpdatePosition(idx, 0)
                showTocSheet = false
            },
            onDismiss = { showTocSheet = false }
        )
    }

    if (showSettingsSheet) {
        SettingsSheet(
            settings = settings,
            colors = colors,
            onUpdateSettings = onUpdateSettings,
            onDismiss = { showSettingsSheet = false }
        )
    }
}
