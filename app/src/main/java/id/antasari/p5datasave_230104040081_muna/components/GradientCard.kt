package id.antasari.p5datasave_230104040081_muna.ui.components // Menggunakan package yang benar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp


@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GradientCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    chips: List<String> = emptyList(),
    from: Color,
    to: Color,
    onClick: () -> Unit
) {
    // Membuat brush untuk gradasi linear
    val grad = Brush.linearGradient(listOf(from, to))

    Surface(
        // Rantai modifier harus berada di dalam parameter `modifier`
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp)) // Memberikan bentuk rounded
            .clickable(onClick = onClick), // Membuat kartu bisa diklik
        tonalElevation = 2.dp
    ) {
        Box(
            modifier = Modifier
                .background(grad) // Menerapkan gradasi sebagai background
                .padding(20.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                // Baris untuk Ikon dan Judul
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title, // Deskripsi konten yang lebih baik
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                    Text(
                        text = title,
                        color = Color.White,
                        style = MaterialTheme.typography.titleMedium
                    )
                }

                // Menampilkan subjudul jika tidak kosong
                if (subtitle.isNotEmpty()) {
                    Text(
                        text = subtitle,
                        color = Color.White.copy(alpha = 0.85f),
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                // Menampilkan chip jika list tidak kosong
                if (chips.isNotEmpty()) {
                    // FlowRow agar chip bisa wrap ke baris baru secara otomatis
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        chips.forEach { chipText ->
                            MunaChip(text = chipText, onGradient = true)
                        }
                    }
                }
            }
        }
    }
}
