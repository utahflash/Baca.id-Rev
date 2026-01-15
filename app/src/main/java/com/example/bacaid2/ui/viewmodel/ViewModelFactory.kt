package com.example.bacaid2.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.bacaid2.data.repository.BukuRepository
import com.example.bacaid2.data.repository.PeminjamanRepository
import com.example.bacaid2.data.repository.UserRepository

class ViewModelFactory(
    private val userRepository: UserRepository? = null,
    private val bukuRepository: BukuRepository? = null,
    private val peminjamanRepository: PeminjamanRepository? = null
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(AuthViewModel::class.java) -> {
                AuthViewModel(userRepository!!) as T
            }
            modelClass.isAssignableFrom(BukuViewModel::class.java) -> {
                BukuViewModel(bukuRepository!!) as T
            }
            modelClass.isAssignableFrom(PeminjamanViewModel::class.java) -> {
                PeminjamanViewModel(peminjamanRepository!!) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}