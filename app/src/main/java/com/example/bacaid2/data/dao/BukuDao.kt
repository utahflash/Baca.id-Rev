package com.example.bacaid2.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.bacaid2.data.entity.BukuEntity

@Dao
interface BukuDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBuku(buku: BukuEntity)

    @Update
    suspend fun updateBuku(buku: BukuEntity)

    @Delete
    suspend fun deleteBuku(buku: BukuEntity)

    @Query("SELECT * FROM buku ORDER BY judul ASC")
    fun getAllBuku(): LiveData<List<BukuEntity>>

    @Query("SELECT * FROM buku WHERE judul LIKE :query OR penulis LIKE :query")
    fun searchBuku(query: String): LiveData<List<BukuEntity>>

    @Query("SELECT * FROM buku WHERE id = :id")
    fun getBukuById(id: Int): LiveData<BukuEntity>
}