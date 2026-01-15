package com.example.bacaid2.data.repository

import androidx.lifecycle.LiveData
import com.example.bacaid2.data.dao.BukuDao
import com.example.bacaid2.data.entity.BukuEntity

class BukuRepository(private val bukuDao: BukuDao) {
    val allBuku: LiveData<List<BukuEntity>> = bukuDao.getAllBuku()

    suspend fun insertBuku(buku: BukuEntity) = bukuDao.insertBuku(buku)
    
    suspend fun updateBuku(buku: BukuEntity) = bukuDao.updateBuku(buku)
    
    suspend fun deleteBuku(buku: BukuEntity) = bukuDao.deleteBuku(buku)
    
    fun searchBuku(query: String) = bukuDao.searchBuku("%$query%")
    
    fun getBukuById(id: Int) = bukuDao.getBukuById(id)
}