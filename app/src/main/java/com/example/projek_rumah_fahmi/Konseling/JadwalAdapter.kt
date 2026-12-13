package com.example.projek_rumah_fahmi.Konseling

import android.annotation.SuppressLint
import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.projek_rumah_fahmi.R
import com.example.projek_rumah_fahmi.data.model.JadwalKonseling
import com.example.projek_rumah_fahmi.databinding.ItemJadwalBinding
import java.text.SimpleDateFormat
import java.util.Locale

class JadwalAdapter(
    private val onEdit: (JadwalKonseling) -> Unit,
    private val onDelete: (JadwalKonseling) -> Unit
) : RecyclerView.Adapter<JadwalAdapter.JadwalViewHolder>() {

    private val items = mutableListOf<JadwalKonseling>()
    private val inputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    private val outputFormat = SimpleDateFormat("EEEE, dd MMM yyyy", Locale.forLanguageTag("id-ID"))

    class JadwalViewHolder(val binding: ItemJadwalBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JadwalViewHolder {
        val binding = ItemJadwalBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return JadwalViewHolder(binding)
    }

    override fun onBindViewHolder(holder: JadwalViewHolder, position: Int) {
        val j = items[position]
        val context = holder.itemView.context
        val tanggal = runCatching { outputFormat.format(inputFormat.parse(j.tanggal)!!) }
            .getOrDefault(j.tanggal)

        // Warna badge status memakai palet mood MindSpace
        val (bg, text) = when (j.status) {
            "Terjadwal" -> R.color.mood_calm_bg to R.color.mood_calm_text
            "Selesai" -> R.color.mood_okay_bg to R.color.mood_okay_text
            else -> R.color.mood_happy_bg to R.color.mood_happy_text
        }

        with(holder.binding) {
            tvStatus.text = j.status
            tvStatus.setTextColor(ContextCompat.getColor(context, text))
            tvStatus.backgroundTintList = ColorStateList.valueOf(ContextCompat.getColor(context, bg))
            tvWaktu.text = "$tanggal • ${j.jam.take(5)}"
            tvTopik.text = j.topik
            tvKonselor.text = j.konselor?.let { "👤 ${it.nama} — ${it.spesialisasi}" } ?: "👤 -"
            btnEdit.setOnClickListener { onEdit(j) }
            btnDelete.setOnClickListener { onDelete(j) }
        }
    }

    override fun getItemCount(): Int = items.size

    @SuppressLint("NotifyDataSetChanged")
    fun updateData(newItems: List<JadwalKonseling>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }
}
