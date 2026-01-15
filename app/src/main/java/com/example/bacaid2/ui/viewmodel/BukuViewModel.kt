package com.example.bacaid2.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.switchMap
import androidx.lifecycle.viewModelScope
import com.example.bacaid2.data.entity.BukuEntity
import com.example.bacaid2.data.repository.BukuRepository
import kotlinx.coroutines.launch

class BukuViewModel(private val repository: BukuRepository) : ViewModel() {

    val allBuku: LiveData<List<BukuEntity>> = repository.allBuku

    private val _searchQuery = MutableLiveData<String>()
    val searchResult: LiveData<List<BukuEntity>> = _searchQuery.switchMap { query ->
        repository.searchBuku(query)
    }

    fun searchBuku(query: String) {
        _searchQuery.value = query
    }

    fun insertBuku(buku: BukuEntity) {
        viewModelScope.launch {
            repository.insertBuku(buku)
        }
    }

    fun updateBuku(buku: BukuEntity) {
        viewModelScope.launch {
            repository.updateBuku(buku)
        }
    }

    fun deleteBuku(buku: BukuEntity) {
        viewModelScope.launch {
            repository.deleteBuku(buku)
        }
    }

    fun getBukuById(id: Int): LiveData<BukuEntity> {
        return repository.getBukuById(id)
    }
}