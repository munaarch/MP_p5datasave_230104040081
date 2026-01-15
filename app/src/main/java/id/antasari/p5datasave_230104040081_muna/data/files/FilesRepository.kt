package id.antasari.p5datasave_230104040081_muna.data.files

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.util.Locale

// Data model untuk metadata catatan
data class NoteMeta(
    val id: String,       // ID unik (timestamp string)
    val title: String,    // Judul catatan
    val fileName: String, // Nama file .txt di notesDir
    val createdAt: Long,
    val updatedAt: Long,
    val length: Int       // Panjang isi catatan
)

// Kelas utama untuk manajemen file catatan
class FilesRepository(private val context: Context) {

    // Folder tempat menyimpan catatan di internal storage
    private val notesDir = File(context.filesDir, "Muna_notes").apply { mkdirs() }

    // File JSON untuk menyimpan daftar metadata catatan
    private val indexFile = File(notesDir, "_index.json")

    // =============================
    // Public API
    // =============================

    /** Mengambil semua catatan, diurutkan berdasarkan update terbaru. */
    fun listNotes(): List<NoteMeta> =
        loadIndex().sortedByDescending { it.updatedAt }

    /** Membaca isi catatan berdasarkan ID-nya. */
    fun readNote(id: String): Pair<NoteMeta, String>? {
        val index = loadIndex()
        val meta = index.find { it.id == id } ?: return null
        val file = File(notesDir, meta.fileName)
        val content = runCatching { file.readText() }.getOrDefault("")
        return meta.copy(length = content.length) to content
    }

    /**
     * Menyimpan catatan baru atau memperbarui catatan yang ada.
     * @param id null jika catatan baru, atau ID lama untuk update.
     * @return ID catatan yang disimpan.
     */
    fun saveNote(title: String, content: String, id: String? = null): String {
        val index = loadIndex().toMutableList()
        val now = System.currentTimeMillis()

        return if (id == null) {
            // === Buat Catatan Baru ===
            val newId = now.toString()
            val slug = slugify(title)
            val fileName = "${newId}_${slug}.txt"
            File(notesDir, fileName).writeText(content)

            val meta = NoteMeta(
                id = newId,
                title = title.ifBlank { "Untitled" },
                fileName = fileName,
                createdAt = now,
                updatedAt = now,
                length = content.length
            )

            index.add(meta)
            saveIndex(index)
            newId
        } else {
            // === Perbarui Catatan Lama ===
            val pos = index.indexOfFirst { it.id == id }
            if (pos < 0) {
                // Jika ID tidak ditemukan, buat catatan baru
                return saveNote(title, content, id = null)
            }

            val old = index[pos]
            File(notesDir, old.fileName).writeText(content)

            val updated = NoteMeta(
                id = id,
                title = title.ifBlank { "Untitled" },
                fileName = old.fileName,
                createdAt = old.createdAt, // Pertahankan tanggal pembuatan lama
                updatedAt = now,
                length = content.length
            )

            index[pos] = updated
            saveIndex(index)
            id
        }
    }

    /** Menghapus catatan berdasarkan ID. */
    fun deleteNote(id: String): Boolean {
        val index = loadIndex().toMutableList()
        val pos = index.indexOfFirst { it.id == id }
        if (pos < 0) return false

        val meta = index[pos]
        File(notesDir, meta.fileName).delete()
        index.removeAt(pos)
        saveIndex(index)
        return true
    }

    // =============================
    // Internal Helper Functions
    // =============================

    /** Membuat nama file yang aman dari teks mentah. */
    private fun slugify(raw: String): String {
        val s = raw.lowercase(Locale.ROOT)
            .replace(Regex("[^a-z0-9]+"), "_")
            .trim('_')
        return if (s.isBlank()) "note" else s.take(32)
    }

    /** Memuat daftar metadata dari file _index.json. */
    private fun loadIndex(): MutableList<NoteMeta> = runCatching {
        if (!indexFile.exists()) return mutableListOf()
        val arr = JSONArray(indexFile.readText())
        (0 until arr.length()).map { i ->
            val o = arr.getJSONObject(i)
            NoteMeta(
                id = o.getString("id"),
                title = o.optString("title", "Untitled"),
                fileName = o.getString("fileName"),
                createdAt = o.optLong("createdAt", 0L),
                updatedAt = o.optLong("updatedAt", 0L),
                length = o.optInt("length", 0)
            )
        }.toMutableList()
    }.getOrElse { mutableListOf() }

    /** Menyimpan daftar metadata ke file _index.json. */
    private fun saveIndex(list: List<NoteMeta>) {
        val arr = JSONArray()
        list.forEach { n ->
            val o = JSONObject()
            o.put("id", n.id)
            o.put("title", n.title)
            o.put("fileName", n.fileName)
            o.put("createdAt", n.createdAt)
            o.put("updatedAt", n.updatedAt)
            o.put("length", n.length)
            arr.put(o)
        }
        indexFile.writeText(arr.toString())
    }
}
