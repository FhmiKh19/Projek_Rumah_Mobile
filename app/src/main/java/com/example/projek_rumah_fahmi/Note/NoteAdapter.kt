package com.example.projek_rumah_fahmi.Note

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.projek_rumah_fahmi.data.entity.NoteEntity
import com.example.projek_rumah_fahmi.databinding.ItemNoteBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class NoteAdapter(
    private val notes: List<NoteEntity>,
    private val onEdit: (NoteEntity) -> Unit,      // P14: callback edit
    private val onDelete: (NoteEntity) -> Unit
) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    private val dateFormat = SimpleDateFormat("EEEE, dd MMM yyyy • HH:mm", Locale.forLanguageTag("id-ID"))

    class NoteViewHolder(val binding: ItemNoteBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val binding = ItemNoteBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note = notes[position]
        val mood = MoodType.from(note.mood)
        val context = holder.itemView.context

        with(holder.binding) {
            // Badge mood dengan warna sesuai palet MindSpace
            tvMoodEmoji.text = mood.emoji
            tvMoodLabel.text = mood.label
            tvMoodLabel.setTextColor(ContextCompat.getColor(context, mood.textColor))
            layoutMoodBadge.backgroundTintList =
                ColorStateList.valueOf(ContextCompat.getColor(context, mood.bgColor))

            tvTitle.text = note.title
            tvContent.text = note.content
            tvDate.text = dateFormat.format(Date(note.createdAt))

            // P14: tombol edit dan klik kartu sama-sama membuka form Edit
            btnEdit.setOnClickListener { onEdit(note) }
            root.setOnClickListener { onEdit(note) }

            btnDelete.setOnClickListener {
                MaterialAlertDialogBuilder(context)
                    .setTitle("Hapus Catatan Hati")
                    .setMessage("Catatan ini akan dihapus permanen dari perangkatmu. Yakin?")
                    .setPositiveButton("Ya") { _, _ -> onDelete(note) }
                    .setNegativeButton("Batal", null)
                    .show()
            }
        }
    }

    override fun getItemCount(): Int = notes.size
}
