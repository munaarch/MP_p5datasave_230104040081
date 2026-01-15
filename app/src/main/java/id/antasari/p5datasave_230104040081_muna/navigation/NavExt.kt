package id.antasari.p5datasave_230104040081_muna.navigation // <-- Package-mu

import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination

/**
 * Navigasi yang konsisten untuk BottomBar & card:
 * - popUpTo ke startDestination (saveState) [cite: 2185]
 * - launchSingleTop (hindari duplikasi) [cite: 2186]
 * - restoreState (balik ke state lama jika ada) [cite: 2187]
 */
fun NavController.navigateSingleTopTo(route: String) {
    this.navigate(route) {
        // Kembali ke layar awal di back stack
        popUpTo(this@navigateSingleTopTo.graph.findStartDestination().id) {
            saveState = true // Simpan state layar sebelumnya
        }
        // Hindari menumpuk layar yang sama jika diklik berulang
        launchSingleTop = true
        // Kembalikan state jika pernah dibuka sebelumnya
        restoreState = true
    }
}