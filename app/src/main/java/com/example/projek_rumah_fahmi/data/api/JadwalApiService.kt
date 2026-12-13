package com.example.projek_rumah_fahmi.data.api

import com.example.projek_rumah_fahmi.data.model.JadwalKonseling
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Query


interface JadwalApiService {

    @Headers("Accept-Profile: mobile")
    @GET("jadwal_konseling")
    suspend fun getJadwal(
        @Header("apikey") apiKey: String,
        @Query("select") columns: String = "*,konselor(nama,spesialisasi)",
        @Query("order") order: String = "tanggal.asc,jam.asc"
    ): List<JadwalKonseling>

    @Headers("Content-Profile: mobile")
    @POST("jadwal_konseling")
    suspend fun addJadwal(
        @Header("apikey") apiKey: String,
        @Body body: Map<String, @JvmSuppressWildcards Any>
    ): Response<Unit>

    @Headers("Content-Profile: mobile")
    @PATCH("jadwal_konseling")
    suspend fun editJadwal(
        @Header("apikey") apiKey: String,
        @Query("id") idFilter: String,
        @Body body: Map<String, @JvmSuppressWildcards Any>
    ): Response<Unit>

    @Headers("Content-Profile: mobile")
    @DELETE("jadwal_konseling")
    suspend fun deleteJadwal(
        @Header("apikey") apiKey: String,
        @Query("id") idFilter: String
    ): Response<Unit>
}
