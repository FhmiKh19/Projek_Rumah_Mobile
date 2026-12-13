package com.example.projek_rumah_fahmi.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val mood: String,          // HAPPY, CALM, OKAY, SAD, ANXIOUS (lihat MoodType)
    val title: String,
    val content: String,
    val createdAt: Long = System.currentTimeMillis()
)
