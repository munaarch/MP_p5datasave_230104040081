package id.antasari.p5datasave_230104040081_muna.ui.screens

import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Savings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import id.antasari.p5datasave_230104040081_muna.ui.components.InfoBanner
import id.antasari.p5datasave_230104040081_muna.ui.components.MunaChip

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AboutScreen() {
    val ctx = LocalContext.current
    val pkg = ctx.packageName
    val pm = ctx.packageManager

    // Ambil informasi versi aplikasi
    val pInfo = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        pm.getPackageInfo(pkg, PackageManager.PackageInfoFlags.of(0))
    } else {
        @Suppress("DEPRECATION")
        pm.getPackageInfo(pkg, 0)
    }

    val versionName = pInfo.versionName ?: "-"
    val versionCode: Long = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
        pInfo.longVersionCode
    } else {
        @Suppress("DEPRECATION")
        pInfo.versionCode.toLong()
    }

    // === Layout utama ===
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // === Kartu informasi aplikasi ===
        Surface(
            shape = MaterialTheme.shapes.large,
            tonalElevation = 1.dp
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Judul
                Text(
                    text = "About Muna App",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                // Identitas aplikasi
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Savings,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "Muna App",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = "Keep-Value Data Saver",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Informasi package & versi
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    tonalElevation = 0.dp
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        RowInfo("Package", pkg)
                        RowInfo("Version", "$versionName ($versionCode)")
                    }
                }

                // Tips singkat
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.width(6.dp))
                    Text("Quick Tips", style = MaterialTheme.typography.titleSmall)
                }

                // Kumpulan tips dengan chip
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    MunaChip("SharedPreferences = key-value")
                    MunaChip("Cocok: data kecil")
                    MunaChip("File Handling = teks panjang")
                    MunaChip("Internal storage (aman)")
                    MunaChip("Tanpa runtime permission")
                    MunaChip("Material 3 + Compose")
                }

                // Banner info tambahan
                InfoBanner(
                    text = "Praktikum menekankan pemisahan layer: UI → ViewModel → Repository agar kode mudah diuji & dipelihara."
                )

                // Tombol untuk membagikan aplikasi
                FilledTonalButton(
                    onClick = {
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(
                                Intent.EXTRA_TEXT,
                                "Cek aplikasi Muna App: praktik menyimpan data sederhana (SharedPreferences & File Handling).\n" +
                                        "Package: $pkg, Version: $versionName ($versionCode)."
                            )
                        }
                        ctx.startActivity(Intent.createChooser(intent, "Share Muna App"))
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Share App")
                }
            }
        }

        // === Kartu Branding dan Tujuan ===
        Surface(
            shape = MaterialTheme.shapes.large,
            tonalElevation = 1.dp,
            color = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text("Branding & Goal", style = MaterialTheme.typography.titleSmall)
                Text(
                    text = "Muna membantu memahami perbedaan penyimpanan data sederhana: " +
                            "saat memilih key-value vs file teks, sekaligus praktik arsitektur bersih pada Android Compose.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Spacer(Modifier.height(4.dp))
    }
}

/**
 * Komponen baris untuk menampilkan label dan nilai info secara sejajar.
 */
@Composable
private fun RowInfo(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.labelMedium)
        Text(value, style = MaterialTheme.typography.bodySmall, color = Color.Unspecified)
    }
}
