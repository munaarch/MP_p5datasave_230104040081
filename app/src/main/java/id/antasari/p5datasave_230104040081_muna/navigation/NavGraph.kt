package id.antasari.p5datasave_230104040081_muna.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import id.antasari.p5datasave_230104040081_muna.ui.screens.AboutScreen
import id.antasari.p5datasave_230104040081_muna.ui.screens.FilesScreen
import id.antasari.p5datasave_230104040081_muna.ui.screens.HomeScreen
import id.antasari.p5datasave_230104040081_muna.ui.screens.SharedPrefsScreen


@Composable
fun NavGraph(
    nav: NavHostController,
    pad: PaddingValues,
    onDarkChanged: (Boolean) -> Unit
) {
    NavHost(
        navController = nav,
        startDestination = Dest.startRoute,
        modifier = Modifier.padding(pad)
    ) {
        composable(Dest.Home.route) { HomeScreen(nav) }
        // Berikan callback-nya ke SharedPrefsScreen
        composable(Dest.SP.route) { SharedPrefsScreen(onDarkChanged = onDarkChanged) }
        composable(Dest.Files.route) { FilesScreen() }
        composable(Dest.About.route) { AboutScreen() }
    }
}