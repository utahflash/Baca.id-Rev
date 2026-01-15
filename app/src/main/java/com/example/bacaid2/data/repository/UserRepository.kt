package com.example.bacaid2.data.repository

import androidx.lifecycle.LiveData
import com.example.bacaid2.data.dao.UserDao
import com.example.bacaid2.data.entity.UserEntity

class UserRepository(private val userDao: UserDao) {
    suspend fun insertUser(user: UserEntity) = userDao.insertUser(user)
    
    suspend fun updateUser(user: UserEntity) = userDao.updateUser(user)
    
    suspend fun login(email: String, password: String) = userDao.login(email, password)
    
    suspend fun getUserByEmail(email: String) = userDao.getUserByEmail(email)
    
    fun getUserById(id: Int): LiveData<UserEntity> = userDao.getUserById(id)
}