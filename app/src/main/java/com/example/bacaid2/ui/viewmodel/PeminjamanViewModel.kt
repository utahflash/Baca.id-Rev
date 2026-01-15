package com.example.bacaid2.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bacaid2.data.entity.PeminjamanEntity
import com.example.bacaid2.data.entity.PeminjamanWithBuku
import com.example.bacaid2.data.repository.PeminjamanRepository
import kotlinx.coroutines.launch

class PeminjamanViewModel(private val repository: PeminjamanRepository) : ViewModel() {

    fun getPeminjamanWithBukuByUser(userId: Int): LiveData<List<PeminjamanWithBuku>> {
        return repository.getPeminjamanWithBukuByUser(userId)
    }

    fun pinjamBuku(peminjaman: PeminjamanEntity) {
        viewModelScope.launch {
            repository.insertPeminjaman(peminjaman)
        }
    }
}