package com.example.bacaid2.data.repository

import androidx.lifecycle.LiveData
import com.example.bacaid2.data.dao.PeminjamanDao
import com.example.bacaid2.data.entity.PeminjamanEntity
import com.example.bacaid2.data.entity.PeminjamanWithBuku

class PeminjamanRepository(private val peminjamanDao: PeminjamanDao) {
    fun getPeminjamanWithBukuByUser(userId: Int): LiveData<List<PeminjamanWithBuku>> = 
        peminjamanDao.getPeminjamanWithBukuByUser(userId)

    suspend fun insertPeminjaman(peminjaman: PeminjamanEntity) = 
        peminjamanDao.insertPeminjaman(peminjaman)
}