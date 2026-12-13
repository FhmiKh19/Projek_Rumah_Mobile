package com.example.projek_rumah_fahmi.Journal

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.projek_rumah_fahmi.DetailActivity
import com.example.projek_rumah_fahmi.databinding.ItemJournalBinding
import com.google.android.material.snackbar.Snackbar

class JournalAdapter(
    private var entries: List<JournalModel>,
    private val onItemClick: ((JournalModel) -> Unit)? = null
) : RecyclerView.Adapter<JournalAdapter.JournalViewHolder>() {

    inner class JournalViewHolder(val binding: ItemJournalBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JournalViewHolder {
        val binding = ItemJournalBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return JournalViewHolder(binding)
    }

    override fun onBindViewHolder(holder: JournalViewHolder, position: Int) {
        val data = entries[position]
        with(holder.binding) {
            txtItemEmoji.text = data.moodEmoji
            txtItemMood.text = data.moodName
            txtItemMood.setTextColor(Color.parseColor(data.moodTextColor))
            layoutMoodBadge.backgroundTintList = ColorStateList.valueOf(Color.parseColor(data.moodBgColor))

            txtItemTime.text = data.timeAgo
            txtItemNote.text = data.note

            txtTag1.text = data.tag1
            txtTag2.text = data.tag2
            if (data.tag3 != null) {
                txtTag3.visibility = View.VISIBLE
                txtTag3.text = data.tag3
            } else {
                txtTag3.visibility = View.GONE
            }

            root.setOnClickListener {
                if (onItemClick != null) {
                    onItemClick.invoke(data)
                } else {
                    val context = root.context
                    val intent = Intent(context, DetailActivity::class.java)
                    intent.putExtra("SENDER", data.moodName)
                    intent.putExtra("PESAN", data.note)
                    intent.putExtra("EMOJI", data.moodEmoji)
                    intent.putExtra("TIME", data.timeAgo)
                    val tags = "${data.tag1}  •  ${data.tag2}${if (data.tag3 != null) "  •  " + data.tag3 else ""}"
                    intent.putExtra("TAGS", tags)
                    context.startActivity(intent)
                }
            }

            txtItemMenuDots.setOnClickListener {
                Snackbar.make(root, "Opsi untuk entri ${data.moodName}", Snackbar.LENGTH_SHORT).show()
            }
        }
    }

    override fun getItemCount(): Int = entries.size

    fun updateData(newEntries: List<JournalModel>) {
        entries = newEntries
        notifyDataSetChanged()
    }
}
