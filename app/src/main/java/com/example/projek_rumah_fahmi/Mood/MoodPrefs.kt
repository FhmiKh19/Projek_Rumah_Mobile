package com.example.projek_rumah_fahmi.Mood

import android.content.Context
import androidx.annotation.ColorRes
import com.example.projek_rumah_fahmi.R

/**
 * Menyimpan mood yang sedang dipilih supaya Home dan halaman Mood selalu sinkron.
 */
object MoodPrefs {
    private const val PREF_NAME = "user_pref"
    private const val KEY_MOOD = "current_mood"
    const val DEFAULT_MOOD = "Calm"

    val MOODS = listOf("Happy", "Calm", "Okay", "Sad", "Anxious")

    fun get(context: Context): String =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .getString(KEY_MOOD, DEFAULT_MOOD) ?: DEFAULT_MOOD

    fun set(context: Context, mood: String) {
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .edit().putString(KEY_MOOD, mood).apply()
    }

    /** Warna border kartu saat mood ini TIDAK dipilih. */
    @ColorRes
    fun borderColor(mood: String): Int = when (mood) {
        "Happy" -> R.color.mood_happy_border
        "Okay" -> R.color.mood_okay_border
        "Sad" -> R.color.mood_sad_border
        "Anxious" -> R.color.mood_anxious_border
        else -> R.color.mood_calm_border_soft
    }
}
