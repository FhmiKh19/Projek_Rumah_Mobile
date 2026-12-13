package com.example.projek_rumah_fahmi.data.api

import com.example.projek_rumah_fahmi.data.model.Konselor
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Query


interface KonselorApiService {

    @Headers("Accept-Profile: mobile")
    @GET("konselor")
    suspend fun getKonselor(
        @Header("apikey") apiKey: String,
        @Query("select") columns: String = "*",
        @Query("order") order: String = "nama.asc"
    ): List<Konselor>

    @Headers("Content-Profile: mobile")
    @POST("konselor")
    suspend fun addKonselor(
        @Header("apikey") apiKey: String,
        @Body body: Map<String, @JvmSuppressWildcards Any>
    ): Response<Unit>

    @Headers("Content-Profile: mobile")
    @PATCH("konselor")
    suspend fun editKonselor(
        @Header("apikey") apiKey: String,
        @Query("id") idFilter: String,
        @Body body: Map<String, @JvmSuppressWildcards Any>
    ): Response<Unit>

    @Headers("Content-Profile: mobile")
    @DELETE("konselor")
    suspend fun deleteKonselor(
        @Header("apikey") apiKey: String,
        @Query("id") idFilter: String
    ): Response<Unit>
}
