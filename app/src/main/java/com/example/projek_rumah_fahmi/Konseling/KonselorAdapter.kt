package com.example.projek_rumah_fahmi.Konseling

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.projek_rumah_fahmi.data.model.Konselor
import com.example.projek_rumah_fahmi.databinding.ItemKonselorBinding

/** Adapter hanya menampilkan data; request Retrofit dijalankan di Fragment. */
class KonselorAdapter(
    private val onEdit: (Konselor) -> Unit,
    private val onDelete: (Konselor) -> Unit
) : RecyclerView.Adapter<KonselorAdapter.KonselorViewHolder>() {

    private val items = mutableListOf<Konselor>()

    class KonselorViewHolder(val binding: ItemKonselorBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KonselorViewHolder {
        val binding = ItemKonselorBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return KonselorViewHolder(binding)
    }

    override fun onBindViewHolder(holder: KonselorViewHolder, position: Int) {
        val k = items[position]
        with(holder.binding) {
            tvInisial.text = k.nama.trim().firstOrNull()?.uppercase() ?: "?"
            tvNama.text = k.nama
            tvSpesialisasi.text = k.spesialisasi
            tvKontak.text = "📞 ${k.noWhatsapp}  •  ⭐ ${k.pengalamanTahun} th pengalaman"
            btnEdit.setOnClickListener { onEdit(k) }
            btnDelete.setOnClickListener { onDelete(k) }
        }
    }

    override fun getItemCount(): Int = items.size

    @SuppressLint("NotifyDataSetChanged")
    fun updateData(newItems: List<Konselor>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }
}
