package com.example.projek_rumah_fahmi.Info

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import com.bumptech.glide.Glide
import com.example.projek_rumah_fahmi.R
import com.example.projek_rumah_fahmi.databinding.ItemArtikelBinding

/**
 * Pertemuan 7 - Custom Adapter untuk ListView.
 * getView() mengisi item_artikel.xml dengan gambar (Glide), judul, ringkasan, dan sumber.
 */
class ArtikelAdapter(
    private val context: Context,
    private val data: List<ArtikelModel>
) : BaseAdapter() {

    override fun getCount(): Int = data.size

    override fun getItem(position: Int): ArtikelModel = data[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        // Pakai ulang tampilan lama jika ada (convertView) supaya scroll tetap ringan
        val binding = if (convertView == null) {
            ItemArtikelBinding.inflate(LayoutInflater.from(context), parent, false).also {
                it.root.tag = it
            }
        } else {
            convertView.tag as ItemArtikelBinding
        }

        val artikel = getItem(position)
        binding.txtArtikelJudul.text = artikel.judul
        binding.txtArtikelRingkasan.text = artikel.ringkasan
        binding.txtArtikelSumber.text = artikel.sumber

        Glide.with(context)
            .load(artikel.gambarUrl)
            .placeholder(R.drawable.ic_mindspace_logo)
            .error(R.drawable.ic_mindspace_logo)
            .centerCrop()
            .into(binding.imgArtikel)

        return binding.root
    }
}
