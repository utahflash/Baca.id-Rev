package com.example.bacaid2.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "buku")
data class BukuEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val judul: String,
    val penulis: String,
    val tahun: Int,
    val stok: Int,
    val deskripsi: String,
    val coverImageUri: String? = null
)