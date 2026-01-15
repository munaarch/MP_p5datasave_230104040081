package id.antasari.p5datasave_230104040081_muna.data.prefs

import android.content.Context

// Data model untuk menyimpan preferensi pengguna
data class Prefs(
    val name: String = "",
    val nim: String = "",
    val remember: Boolean = false,
    val dark: Boolean = false
)

// Repository untuk mengelola SharedPreferences
class PreferencesRepository(context: Context) {

    // Nama file SharedPreferences
    private val prefs = context.getSharedPreferences("Muna_prefs", Context.MODE_PRIVATE)

    // Key penyimpanan (konstanta)
    private companion object {
        private const val KEY_NAME = "name"
        private const val KEY_NIM = "nim"
        private const val KEY_REMEMBER = "remember"
        private const val KEY_DARK = "dark"
    }

    // =============================
    // Public Functions
    // =============================

    /** Menyimpan data ke SharedPreferences */
    fun save(data: Prefs) {
        prefs.edit()
            .putString(KEY_NAME, data.name)
            .putString(KEY_NIM, data.nim)
            .putBoolean(KEY_REMEMBER, data.remember)
            .putBoolean(KEY_DARK, data.dark)
            .apply()
    }

    /** Memuat data dari SharedPreferences */
    fun load(): Prefs = Prefs(
        name = prefs.getString(KEY_NAME, "") ?: "",
        nim = prefs.getString(KEY_NIM, "") ?: "",
        remember = prefs.getBoolean(KEY_REMEMBER, false),
        dark = prefs.getBoolean(KEY_DARK, false)
    )

    /** Menghapus semua data yang tersimpan */
    fun clear() {
        prefs.edit()
            .remove(KEY_NAME)
            .remove(KEY_NIM)
            .remove(KEY_REMEMBER)
            .remove(KEY_DARK)
            .apply()
    }
}
