package com.example.projek_rumah_fahmi.Note

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.projek_rumah_fahmi.R
import com.example.projek_rumah_fahmi.data.AppDatabase
import com.example.projek_rumah_fahmi.data.entity.NoteEntity
import com.example.projek_rumah_fahmi.databinding.ActivityNoteFormBinding
import kotlinx.coroutines.launch

/**
 * Form Catatan Hati.
 * - Mode Tambah : dibuka tanpa extra -> insert ke Room
 * - Mode Edit (P14): dibuka dengan EXTRA_NOTE_ID -> data lama diisi otomatis -> update ke Room
 */
class NoteFormActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNoteFormBinding
    private lateinit var db: AppDatabase

    // Catatan yang sedang diedit (null = mode tambah)
    private var editingNote: NoteEntity? = null

    companion object {
        const val EXTRA_NOTE_ID = "extra_note_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNoteFormBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db = AppDatabase.getInstance(this)

        // Padding status bar & gesture bar (edge-to-edge)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnBack.setOnClickListener { finish() }

        // P14: cek apakah form dibuka untuk edit
        val noteId = intent.getIntExtra(EXTRA_NOTE_ID, -1)
        if (noteId != -1) loadNoteForEdit(noteId)

        binding.btnSaveNote.setOnClickListener { saveNote() }
    }

    // P14: ambil data lama dari Room lalu isi ke form
    private fun loadNoteForEdit(id: Int) {
        binding.tvFormTitle.text = "Edit Catatan Hati"
        binding.btnSaveNote.text = "Simpan Perubahan"
        lifecycleScope.launch {
            val note = db.noteDao().getById(id)
            if (note == null) {
                Toast.makeText(this@NoteFormActivity, "Catatan tidak ditemukan", Toast.LENGTH_SHORT).show()
                finish()
                return@launch
            }
            editingNote = note
            binding.etTitle.setText(note.title)
            binding.etContent.setText(note.content)
            binding.chipGroupMood.check(chipIdFor(MoodType.from(note.mood)))
        }
    }

    private fun saveNote() {
        val mood = selectedMood()
        val title = binding.etTitle.text.toString().trim()
        val content = binding.etContent.text.toString().trim()

        // Validasi input
        if (mood == null) {
            Toast.makeText(this, "Pilih dulu perasaanmu saat ini ya", Toast.LENGTH_SHORT).show()
            return
        }
        if (title.isBlank() || content.isBlank()) {
            Toast.makeText(this, "Isi semua kolom!", Toast.LENGTH_SHORT).show()
            return
        }

        binding.btnSaveNote.isEnabled = false
        lifecycleScope.launch {
            try {
                val old = editingNote
                if (old == null) {
                    db.noteDao().insert(
                        NoteEntity(mood = mood.name, title = title, content = content)
                    )
                    toast("Terima kasih sudah jujur sama perasaanmu 💙")
                } else {
                    // copy() mempertahankan id & createdAt, hanya mengganti field yang diedit
                    db.noteDao().update(
                        old.copy(mood = mood.name, title = title, content = content)
                    )
                    toast("Catatan berhasil diperbarui ✏️")
                }
                finish()
            } catch (e: Exception) {
                binding.btnSaveNote.isEnabled = true
                toast("Gagal menyimpan catatan")
            }
        }
    }

    private fun toast(msg: String) =
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()

    // Ambil mood dari chip yang dipilih
    private fun selectedMood(): MoodType? = when (binding.chipGroupMood.checkedChipId) {
        R.id.chipHappy -> MoodType.HAPPY
        R.id.chipCalm -> MoodType.CALM
        R.id.chipOkay -> MoodType.OKAY
        R.id.chipSad -> MoodType.SAD
        R.id.chipAnxious -> MoodType.ANXIOUS
        else -> null
    }

    // P14: kebalikan selectedMood(), dipakai saat mengisi form edit
    private fun chipIdFor(mood: MoodType): Int = when (mood) {
        MoodType.HAPPY -> R.id.chipHappy
        MoodType.CALM -> R.id.chipCalm
        MoodType.OKAY -> R.id.chipOkay
        MoodType.SAD -> R.id.chipSad
        MoodType.ANXIOUS -> R.id.chipAnxious
    }
}
