package com.example.projek_rumah_fahmi.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.projek_rumah_fahmi.data.dao.NoteDao
import com.example.projek_rumah_fahmi.data.entity.NoteEntity

/**
 * Pertemuan 12 - RoomDatabase
 * Menghubungkan Entity dan DAO. Memakai pola Singleton
 * supaya instance database cuma dibuat sekali.
 */
@Database(
    entities = [NoteEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "mindspace_database"
                ).build().also { INSTANCE = it }
            }
    }
}
