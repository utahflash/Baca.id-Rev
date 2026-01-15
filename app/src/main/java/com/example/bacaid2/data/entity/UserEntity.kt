package com.example.bacaid2.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nama: String,
    val email: String,
    val password: String,
    val role: String, // "admin" atau "user"
    val fotoProfile: String? = null,
    val birthday: String? = null,
    val gender: String? = null
)