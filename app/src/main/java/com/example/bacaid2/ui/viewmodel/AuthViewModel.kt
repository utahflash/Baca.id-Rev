package com.example.bacaid2.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bacaid2.data.entity.UserEntity
import com.example.bacaid2.data.repository.UserRepository
import kotlinx.coroutines.launch

class AuthViewModel(private val repository: UserRepository) : ViewModel() {

    private val _loginResult = MutableLiveData<UserEntity?>()
    val loginResult: LiveData<UserEntity?> = _loginResult

    private val _registerSuccess = MutableLiveData<Boolean>()
    val registerSuccess: LiveData<Boolean> = _registerSuccess

    fun login(email: String, password: String) {
        viewModelScope.launch {
            val user = repository.login(email, password)
            _loginResult.postValue(user)
        }
    }

    fun register(nama: String, email: String, password: String) {
        viewModelScope.launch {
            val existingUser = repository.getUserByEmail(email)
            if (existingUser == null) {
                val newUser = UserEntity(nama = nama, email = email, password = password, role = "user")
                repository.insertUser(newUser)
                _registerSuccess.postValue(true)
            } else {
                _registerSuccess.postValue(false)
            }
        }
    }

    fun getUserById(id: Int): LiveData<UserEntity> {
        return repository.getUserById(id)
    }

    fun updateUser(user: UserEntity) {
        viewModelScope.launch {
            repository.updateUser(user)
        }
    }
}