package com.example.projek_rumah_fahmi.data.model

import com.google.gson.annotations.SerializedName


data class JadwalKonseling(
    val id: Long,
    @SerializedName("konselor_id")
    val konselorId: Long,
    val tanggal: String,   // format "yyyy-MM-dd"
    val jam: String,       // format "HH:mm:ss"
    val topik: String,
    val status: String,    // Menunggu / Terjadwal / Selesai
    @SerializedName("created_at")
    val createdAt: String? = null,
    val konselor: KonselorRingkas? = null
)

/** Potongan data konselor yang ikut terbawa di hasil GET jadwal. */
data class KonselorRingkas(
    val nama: String,
    val spesialisasi: String
)
