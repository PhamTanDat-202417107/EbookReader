package com.example.ebookreader.ui.reader

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ebookreader.ui.model.LineHeightOption
import com.example.ebookreader.ui.model.ReaderSettings
import com.example.ebookreader.ui.theme.AppIcons
import com.example.ebookreader.ui.theme.ReaderColors
import com.example.ebookreader.ui.theme.ReaderThemeMode

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsSheet(
    settings: ReaderSettings,
    colors: ReaderColors,
    onUpdateSettings: (ReaderSettings) -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = colors.sheet,
        contentColor = colors.text,
        dragHandle = null
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Cài đặt chữ",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.text
                )
                IconButton(onClick = onDismiss) {
                    Icon(
                        imageVector = AppIcons.Close,
                        contentDescription = "Đóng",
                        tint = colors.text
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Cỡ chữ: A- / A+
            SettingRow(label = "Cỡ chữ", textColor = colors.text) {
                OptionChip(
                    text = "A−",
                    selected = false,
                    colors = colors,
                    onClick = {
                        if (settings.fontSizeSp > 12) {
                            onUpdateSettings(settings.copy(fontSizeSp = settings.fontSizeSp - 2))
                        }
                    }
                )
                Text(
                    text = "${settings.fontSizeSp}",
                    fontSize = 13.sp,
                    color = colors.text,
                    modifier = Modifier.width(28.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
                OptionChip(
                    text = "A+",
                    selected = false,
                    colors = colors,
                    onClick = {
                        if (settings.fontSizeSp < 26) {
                            onUpdateSettings(settings.copy(fontSizeSp = settings.fontSizeSp + 2))
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Giãn dòng
            SettingRow(label = "Giãn dòng", textColor = colors.text) {
                LineHeightOption.entries.forEach { option ->
                    OptionChip(
                        text = option.label,
                        selected = settings.lineHeight == option,
                        colors = colors,
                        onClick = { onUpdateSettings(settings.copy(lineHeight = option)) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Phông chữ
            SettingRow(label = "Phông chữ", textColor = colors.text) {
                OptionChip(
                    text = "Serif",
                    selected = settings.isSerif,
                    colors = colors,
                    onClick = { onUpdateSettings(settings.copy(isSerif = true)) }
                )
                OptionChip(
                    text = "Sans",
                    selected = !settings.isSerif,
                    colors = colors,
                    onClick = { onUpdateSettings(settings.copy(isSerif = false)) }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Theme đọc
            SettingRow(label = "Nền đọc", textColor = colors.text) {
                ReaderThemeMode.entries.forEach { mode ->
                    OptionChip(
                        text = mode.label,
                        selected = settings.themeMode == mode,
                        colors = colors,
                        onClick = { onUpdateSettings(settings.copy(themeMode = mode)) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun SettingRow(
    label: String,
    textColor: androidx.compose.ui.graphics.Color,
    content: @Composable () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = 13.sp,
            color = textColor.copy(alpha = 0.75f)
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            content()
        }
    }
}

@Composable
private fun OptionChip(
    text: String,
    selected: Boolean,
    colors: ReaderColors,
    onClick: () -> Unit
) {
    OutlinedButton(
        onClick = onClick,
        shape = RoundedCornerShape(6.dp),
        border = BorderStroke(
            width = if (selected) 1.5.dp else 1.dp,
            color = if (selected) colors.accent else colors.text.copy(alpha = 0.22f)
        ),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
        modifier = Modifier.height(34.dp)
    ) {
        Text(
            text = text,
            fontSize = 12.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            color = if (selected) colors.accent else colors.text
        )
    }
}
