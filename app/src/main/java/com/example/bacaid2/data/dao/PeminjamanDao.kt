package com.example.bacaid2.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.bacaid2.data.entity.PeminjamanEntity
import com.example.bacaid2.data.entity.PeminjamanWithBuku

@Dao
interface PeminjamanDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPeminjaman(peminjaman: PeminjamanEntity)

    @Update
    suspend fun updatePeminjaman(peminjaman: PeminjamanEntity)

    @Transaction
    @Query("SELECT * FROM peminjaman WHERE userId = :userId")
    fun getPeminjamanWithBukuByUser(userId: Int): LiveData<List<PeminjamanWithBuku>>

    @Query("SELECT * FROM peminjaman")
    fun getAllPeminjaman(): LiveData<List<PeminjamanEntity>>
}