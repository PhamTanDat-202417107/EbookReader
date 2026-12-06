package com.example.ebookreader.ui.model

import androidx.compose.ui.graphics.Color
import com.example.ebookreader.ui.theme.ReaderThemeMode

data class Chapter(
    val title: String,
    val pages: List<String>
)

data class Book(
    val id: Long,
    val title: String,
    val author: String,
    val coverColor: Color,
    val currentChapter: Int = 0,
    val currentPage: Int = 0,
    val chapters: List<Chapter> = defaultSampleChapters
) {
    fun progressPercent(): Int {
        val totalPages = chapters.sumOf { it.pages.size }.coerceAtLeast(1)
        var completed = 0
        for (i in 0 until currentChapter.coerceAtMost(chapters.size)) {
            completed += chapters[i].pages.size
        }
        completed += (currentPage + 1).coerceAtMost(chapters.getOrNull(currentChapter)?.pages?.size ?: 1)
        return ((completed.toFloat() / totalPages) * 100).toInt().coerceIn(0, 100)
    }
}

enum class LineHeightOption(val label: String, val multiplier: Float) {
    COMPACT("Hẹp", 1.35f),
    NORMAL("Vừa", 1.6f),
    RELAXED("Rộng", 1.9f)
}

data class ReaderSettings(
    val fontSizeSp: Int = 17,
    val lineHeight: LineHeightOption = LineHeightOption.NORMAL,
    val isSerif: Boolean = true,
    val themeMode: ReaderThemeMode = ReaderThemeMode.LIGHT
)

val defaultSampleChapters = listOf(
    Chapter(
        title = "Chương 1: Khởi đầu",
        pages = listOf(
            "Buổi sáng hôm ấy trời quang đãng, gió nhẹ thổi qua khung cửa sổ nhỏ nhìn ra khu vườn yên tĩnh. Trên bàn gỗ chỉ có một cuốn sách cũ và tách trà còn ấm.\n\nĐọc sách trên thiết bị di động không cần quá nhiều hiệu ứng cầu kỳ. Điều quan trọng nhất là mặt chữ rõ ràng, khoảng lề thoáng và thao tác lật trang tự nhiên.",
            "Khi mọi chi tiết thừa được lược bỏ, người đọc có thể tập trung trọn vẹn vào từng câu chữ. Không biểu đồ thống kê, không thông báo làm phiền, chỉ còn lại trang sách và nhịp đọc của riêng bạn."
        )
    ),
    Chapter(
        title = "Chương 2: Dòng chảy",
        pages = listOf(
            "Chạm nhẹ vào giữa màn hình để gọi thanh điều khiển khi cần xem mục lục hoặc chỉnh cỡ chữ. Chạm lại lần nữa để thanh điều khiển biến mất, trả lại toàn bộ không gian cho trang đọc.",
            "Mỗi cuốn sách đều lưu lại vị trí chương và trang bạn đang dừng, để lần mở tiếp theo bạn có thể đọc nối tiếp ngay lập tức."
        )
    ),
    Chapter(
        title = "Chương 3: Kết thúc",
        pages = listOf(
            "Một ứng dụng đơn giản, ổn định và dễ bảo trì luôn là nền tảng tốt nhất. Từ khung giao diện này, bước tiếp theo sẽ là kết nối Room để lưu thư viện thật và tích hợp Readium để mở file EPUB.",
            "Hết phần đọc thử mẫu."
        )
    )
)

val initialSampleBooks = listOf(
    Book(
        id = 1L,
        title = "Dế Mèn Phiêu Lưu Ký",
        author = "Tô Hoài",
        coverColor = Color(0xFF2B4C3F),
        currentChapter = 0,
        currentPage = 0
    ),
    Book(
        id = 2L,
        title = "Số Đỏ",
        author = "Vũ Trọng Phụng",
        coverColor = Color(0xFF3E4C59),
        currentChapter = 1,
        currentPage = 0
    ),
    Book(
        id = 3L,
        title = "Tắt Đèn",
        author = "Ngô Tất Tố",
        coverColor = Color(0xFF5C4738),
        currentChapter = 0,
        currentPage = 1
    ),
    Book(
        id = 4L,
        title = "Chí Phèo",
        author = "Nam Cao",
        coverColor = Color(0xFF4A3F55),
        currentChapter = 2,
        currentPage = 0
    )
)

val sampleCoverPalette = listOf(
    Color(0xFF264653),
    Color(0xFF2A4D3E),
    Color(0xFF4A4E69),
    Color(0xFF5A3E36)
)
