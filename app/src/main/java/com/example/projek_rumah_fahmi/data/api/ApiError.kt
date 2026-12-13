package com.example.projek_rumah_fahmi.data.api

import android.util.Log
import retrofit2.HttpException
import retrofit2.Response

object ApiError {
    fun from(e: Exception): String {
        val msg = when (e) {
            is HttpException -> "HTTP ${e.code()}: ${e.response()?.errorBody()?.string() ?: e.message()}"
            else -> e.message ?: e.javaClass.simpleName
        }
        Log.e("SupabaseAPI", msg, e)
        return msg
    }

    fun from(response: Response<*>): String {
        val msg = "HTTP ${response.code()}: ${response.errorBody()?.string().orEmpty()}"
        Log.e("SupabaseAPI", msg)
        return msg
    }
}
