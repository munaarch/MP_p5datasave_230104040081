package id.antasari.p5datasave_230104040081_muna

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Savings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import id.antasari.p5datasave_230104040081_muna.data.prefs.PreferencesRepository
import id.antasari.p5datasave_230104040081_muna.navigation.Dest
import id.antasari.p5datasave_230104040081_muna.navigation.NavGraph
import id.antasari.p5datasave_230104040081_muna.navigation.navigateSingleTopTo
import id.antasari.p5datasave_awa.ui.theme.MunaTheme
import androidx.compose.runtime.saveable.rememberSaveable

// === Konstanta UI ===
private val APP_BAR_HEIGHT = 128.dp
private val LOGO_BADGE_SIZE = 56.dp
private val LOGO_BADGE_PADDING = 12.dp

/**
 * Entry point aplikasi.
 * Mengatur konten utama menggunakan Jetpack Compose.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MunaApp() }
    }
}

/**
 * Komponen utama aplikasi.
 * Mengatur navigasi, tema, dan struktur tampilan global (TopBar, BottomBar, dan konten).
 */
@Composable
private fun MunaApp() {
    val nav = rememberNavController()
    val ctx = LocalContext.current
    val repo = remember { PreferencesRepository(ctx) }

    // Menyimpan preferensi tema (gelap/terang)
    var dark by rememberSaveable { mutableStateOf(repo.load().dark) }

    // Mendapatkan route aktif saat ini untuk menandai tab yang sedang dipilih
    val backStackEntry by nav.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    MunaTheme(darkTheme = dark) {
        Scaffold(
            topBar = { MunaTopBar() },
            bottomBar = {
                NavigationBar {
                    Dest.all.forEach { d ->
                        NavigationBarItem(
                            selected = currentRoute == d.route,
                            onClick = { nav.navigateSingleTopTo(d.route) },
                            icon = { Icon(d.icon, contentDescription = d.label) },
                            label = { Text(d.label) }
                        )
                    }
                }
            }
        ) { pad ->
            NavGraph(
                nav = nav,
                pad = pad,
                onDarkChanged = { isDark ->
                    dark = isDark
                    val current = repo.load()
                    repo.save(current.copy(dark = isDark))
                }
            )
        }
    }
}

/**
 * Komponen TopBar kustom untuk aplikasi Muna.
 * Menampilkan logo bundar dan teks nama aplikasi di bagian atas layar.
 */
@Composable
private fun MunaTopBar() {
    val ctx = LocalContext.current

    // Cari resource ID untuk logo aplikasi di folder drawable.
    val logoDrawableId = run {
        val p = ctx.packageName
        fun id(name: String, type: String) = ctx.resources.getIdentifier(name, type, p)

        // Urutan pencarian: ic_muna_foreground → ic_launcher_foreground → 0
        id("ic_muna_foreground", "drawable").takeIf { it != 0 }
            ?: id("ic_launcher_foreground", "drawable").takeIf { it != 0 }
            ?: 0
    }

    Surface(
        tonalElevation = 3.dp,
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.statusBars) // Hindari notch/status bar
                .height(APP_BAR_HEIGHT)
                .padding(vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // === Logo bundar aplikasi ===
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primary
            ) {
                if (logoDrawableId != 0) {
                    // Tampilkan logo dari drawable
                    Icon(
                        painter = painterResource(id = logoDrawableId),
                        contentDescription = "Muna Logo",
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier
                            .size(LOGO_BADGE_SIZE)
                            .padding(LOGO_BADGE_PADDING)
                    )
                } else {
                    // Fallback: gunakan ikon default "Savings"
                    Icon(
                        imageVector = Icons.Outlined.Savings,
                        contentDescription = "Muna Logo",
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier
                            .size(LOGO_BADGE_SIZE)
                            .padding(LOGO_BADGE_PADDING)
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            // === Nama aplikasi ===
            Text(
                text = "Muna",
                style = MaterialTheme.typography.headlineSmall
            )
        }
    }
}
