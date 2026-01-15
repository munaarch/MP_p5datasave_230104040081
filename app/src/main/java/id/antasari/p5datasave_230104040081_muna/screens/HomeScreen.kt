package id.antasari.p5datasave_230104040081_muna.ui.screens

import androidx.compose.animation.core.copy
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.Storage
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.p5datasave_230104040081_muna.navigation.Dest
import id.antasari.p5datasave_230104040081_muna.ui.components.GradientCard
import id.antasari.p5datasave_230104040081_muna.ui.components.MunaChip
import id.antasari.p5datasave_230104040081_muna.ui.components.InfoBanner
import id.antasari.p5datasave_230104040081_muna.ui.theme.Blue
import id.antasari.p5datasave_230104040081_muna.ui.theme.Green
import id.antasari.p5datasave_230104040081_muna.navigation.navigateSingleTopTo

@Composable
fun HomeScreen(nav: NavController) {
    val scroll = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scroll)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Title & badge
        Text(
            text = "Keep-Value Data Saver Lab",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        MunaChip("Educational Practicum Project")

        // Card: SharedPreferences (HIJAU)
        GradientCard(
            icon = Icons.Outlined.Storage,
            title = "SharedPreferences Demo",
            subtitle = "Save small data like name & NIM using key-value pairs",
            chips = listOf("Key-Value", "Persistent"),
            from = Green,
            to = Green.copy(alpha = .82f),
            onClick = { nav.navigateSingleTopTo(Dest.SP.route) }
        )

        // Card: File Handling (BIRU)
        GradientCard(
            icon = Icons.Outlined.Folder,
            title = "File Handling Demo",
            subtitle = "Write & read notes in internal storage",
            chips = listOf("Text Files", "Storage"),
            from = Blue,
            to = Blue.copy(alpha = .85f),
            onClick = { nav.navigateSingleTopTo(Dest.Files.route) }
        )

        // Info banner quick tips kecil
        Spacer(Modifier.height(4.dp))
        InfoBanner("Tip: SharedPreferences cocok untuk data kecil (string/boolean). File lebih fleksibel untuk teks panjang.")
    }
}
