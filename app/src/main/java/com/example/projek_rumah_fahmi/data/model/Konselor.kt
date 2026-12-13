package com.example.projek_rumah_fahmi.data.model

import com.google.gson.annotations.SerializedName


data class Konselor(
    val id: Long,
    val nama: String,
    val spesialisasi: String,
    @SerializedName("no_whatsapp")
    val noWhatsapp: String,
    @SerializedName("pengalaman_tahun")
    val pengalamanTahun: Int,
    @SerializedName("created_at")
    val createdAt: String? = null
)
