package com.example.projek_rumah_fahmi.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


object RetrofitClient {
    const val BASE_URL = "https://bjgdzfsktivokrxtdrbw.supabase.co/rest/v1/"
    const val API_KEY = "sb_publishable_PCq5XfAoRZGJF2X35gtg9A_aGD-Yak_"

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val konselorService: KonselorApiService by lazy {
        retrofit.create(KonselorApiService::class.java)
    }

    val jadwalService: JadwalApiService by lazy {
        retrofit.create(JadwalApiService::class.java)
    }
}
