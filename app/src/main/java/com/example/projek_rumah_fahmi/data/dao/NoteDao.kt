package com.example.projek_rumah_fahmi.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.projek_rumah_fahmi.data.entity.NoteEntity

/**
 * Pertemuan 12 - DAO
 * Pertemuan 14 - ditambah Update, getById, dan search (cari + filter mood)
 */
@Dao
interface NoteDao {
    // Read: catatan terbaru tampil paling atas
    @Query("SELECT * FROM notes ORDER BY createdAt DESC")
    suspend fun getAll(): List<NoteEntity>

    // P14 - Read satu catatan (dipakai form saat mode Edit)
    @Query("SELECT * FROM notes WHERE id = :id LIMIT 1")
    suspend fun getById(id: Int): NoteEntity?

    // P14 - Cari berdasarkan judul/isi + filter mood.
    @Query(
        """
        SELECT * FROM notes
        WHERE (:mood IS NULL OR mood = :mood)
          AND (title LIKE '%' || :keyword || '%' OR content LIKE '%' || :keyword || '%')
        ORDER BY createdAt DESC
        """
    )
    suspend fun search(keyword: String, mood: String?): List<NoteEntity>

    // Create
    @Insert
    suspend fun insert(note: NoteEntity)

    // P14 - Update (melengkapi CRUD)
    @Update
    suspend fun update(note: NoteEntity)

    // Delete
    @Delete
    suspend fun delete(note: NoteEntity)
}
