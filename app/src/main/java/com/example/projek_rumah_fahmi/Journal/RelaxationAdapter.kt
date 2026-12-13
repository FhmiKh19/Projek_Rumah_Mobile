package com.example.projek_rumah_fahmi.Journal

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.projek_rumah_fahmi.R
import com.example.projek_rumah_fahmi.databinding.ItemRelaxationBinding

class RelaxationAdapter(
    private var items: List<RelaxationModel>,
    private val onItemClick: (RelaxationModel) -> Unit
) : RecyclerView.Adapter<RelaxationAdapter.RelaxViewHolder>() {

    inner class RelaxViewHolder(val binding: ItemRelaxationBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RelaxViewHolder {
        val binding = ItemRelaxationBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return RelaxViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RelaxViewHolder, position: Int) {
        val item = items[position]
        with(holder.binding) {
            tvRelaxTitle.text = item.title
            tvRelaxCategory.text = item.category
            tvRelaxDuration.text = item.duration
            tvRelaxDesc.text = item.description

            Glide.with(holder.itemView.context)
                .load(item.imageUrl)
                .placeholder(R.drawable.bg_chip)
                .error(R.drawable.ic_wave)
                .into(imgRelax)

            root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<RelaxationModel>) {
        items = newItems
        notifyDataSetChanged()
    }
}
