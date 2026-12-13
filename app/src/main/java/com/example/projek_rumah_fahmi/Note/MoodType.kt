package com.example.projek_rumah_fahmi.Note

import com.example.projek_rumah_fahmi.R

enum class MoodType(
    val emoji: String,
    val label: String,
    val bgColor: Int,
    val textColor: Int
) {
    HAPPY("😊", "Senang", R.color.mood_happy_bg, R.color.mood_happy_text),
    CALM("😌", "Tenang", R.color.mood_calm_bg, R.color.mood_calm_text),
    OKAY("🙂", "Biasa", R.color.mood_okay_bg, R.color.mood_okay_text),
    SAD("😢", "Sedih", R.color.mood_sad_bg, R.color.mood_sad_text),
    ANXIOUS("😰", "Cemas", R.color.mood_anxious_bg, R.color.mood_anxious_text);

    companion object {
        fun from(name: String): MoodType =
            entries.firstOrNull { it.name == name } ?: OKAY
    }
}
