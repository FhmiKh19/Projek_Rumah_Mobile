package com.example.projek_rumah_fahmi.Note

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projek_rumah_fahmi.R
import com.example.projek_rumah_fahmi.data.AppDatabase
import com.example.projek_rumah_fahmi.data.entity.NoteEntity
import com.example.projek_rumah_fahmi.databinding.FragmentNoteBinding
import kotlinx.coroutines.launch

/**
 * Halaman Catatan Hati: daftar catatan perasaan dari Room,
 * ringkasan mood, tombol tambah (FAB), edit, hapus,
 * serta (P14) pencarian kata kunci dan filter berdasarkan mood.
 */
class FragmentNote : Fragment() {
    private var _binding: FragmentNoteBinding? = null
    private val binding get() = _binding!!
    private lateinit var db: AppDatabase
    private lateinit var adapter: NoteAdapter
    private val notes = mutableListOf<NoteEntity>()

    // P14: state pencarian & filter
    private var keyword = ""
    private var moodFilter: MoodType? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNoteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        db = AppDatabase.getInstance(requireContext())
        adapter = NoteAdapter(
            notes,
            onEdit = { note -> openEditForm(note) },
            onDelete = { note -> deleteNote(note) }
        )

        binding.rvNotes.layoutManager = LinearLayoutManager(requireContext())
        binding.rvNotes.adapter = adapter

        binding.fabAddNote.setOnClickListener {
            startActivity(Intent(requireContext(), NoteFormActivity::class.java))
        }

        // P14: setiap teks berubah -> query ulang ke Room
        binding.etSearch.doAfterTextChanged { text ->
            keyword = text?.toString()?.trim().orEmpty()
            fetchNotes()
        }

        // P14: chip filter mood (single selection, "Semua" = tanpa filter)
        binding.chipGroupFilter.setOnCheckedStateChangeListener { _, checkedIds ->
            moodFilter = when (checkedIds.firstOrNull()) {
                R.id.chipFilterHappy -> MoodType.HAPPY
                R.id.chipFilterCalm -> MoodType.CALM
                R.id.chipFilterOkay -> MoodType.OKAY
                R.id.chipFilterSad -> MoodType.SAD
                R.id.chipFilterAnxious -> MoodType.ANXIOUS
                else -> null
            }
            fetchNotes()
        }
    }

    // Muat ulang data setiap kembali ke halaman ini (misal setelah Simpan/Edit)
    override fun onResume() {
        super.onResume()
        if (_binding != null) fetchNotes()
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun fetchNotes() {
        viewLifecycleOwner.lifecycleScope.launch {
            val allNotes = db.noteDao().getAll()                       // untuk ringkasan
            val result = db.noteDao().search(keyword, moodFilter?.name) // untuk daftar
            notes.clear()
            notes.addAll(result)
            adapter.notifyDataSetChanged()
            updateSummary(allNotes)
            updateEmptyState(allNotes.isEmpty())
        }
    }

    private fun openEditForm(note: NoteEntity) {
        val intent = Intent(requireContext(), NoteFormActivity::class.java)
        intent.putExtra(NoteFormActivity.EXTRA_NOTE_ID, note.id)
        startActivity(intent)
    }

    private fun deleteNote(note: NoteEntity) {
        viewLifecycleOwner.lifecycleScope.launch {
            db.noteDao().delete(note)
            fetchNotes()
        }
    }

    // Tampilan kosong: belum ada catatan sama sekali vs. hasil cari tidak ditemukan
    private fun updateEmptyState(noNotesAtAll: Boolean) {
        val b = _binding ?: return
        b.layoutEmpty.visibility = if (noNotesAtAll) View.VISIBLE else View.GONE
        b.layoutSearch.visibility = if (noNotesAtAll) View.GONE else View.VISIBLE
        b.tvNoResult.visibility =
            if (!noNotesAtAll && notes.isEmpty()) View.VISIBLE else View.GONE
    }

    // Ringkasan dihitung dari SEMUA catatan, bukan hasil filter
    private fun updateSummary(allNotes: List<NoteEntity>) {
        val b = _binding ?: return
        b.cardSummary.visibility = if (allNotes.isEmpty()) View.GONE else View.VISIBLE
        if (allNotes.isEmpty()) return

        b.tvTotalNotes.text = allNotes.size.toString()
        val topMood = allNotes
            .groupingBy { it.mood }
            .eachCount()
            .maxByOrNull { it.value }
            ?.key
            ?.let { MoodType.from(it) }
        b.tvTopMood.text = topMood?.let { "${it.emoji} ${it.label}" } ?: "-"
        b.tvSummaryMessage.text = when (topMood) {
            MoodType.HAPPY, MoodType.CALM -> "Kamu lagi di fase yang baik. Pertahankan ya! 🌿"
            MoodType.OKAY -> "Hari-harimu cukup stabil. Jangan lupa istirahat 🙂"
            MoodType.SAD, MoodType.ANXIOUS -> "Nggak apa-apa merasa berat. Coba latihan napas di tab Journal, atau cerita ke orang terdekat 💙"
            null -> ""
        }
    }

    override fun onDestroyView() {
        binding.rvNotes.adapter = null
        _binding = null
        super.onDestroyView()
    }
}
