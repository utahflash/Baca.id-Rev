package com.example.bacaid2.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "peminjaman",
    foreignKeys = [
        ForeignKey(entity = UserEntity::class,
            parentColumns = ["id"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = BukuEntity::class,
            parentColumns = ["id"],
            childColumns = ["bukuId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class PeminjamanEntity(
    @PrimaryKey(autoGenerate = true) val idPeminjaman: Int = 0,
    val userId: Int,
    val bukuId: Int,
    val tanggalPinjam: String,
    val tanggalKembali: String?,
    val status: String // "Dipinjam" atau "Dikembalikan"
)