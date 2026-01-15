package com.example.bacaid2.data.entity

import androidx.room.Embedded
import androidx.room.Relation

data class PeminjamanWithBuku(
    @Embedded val peminjaman: PeminjamanEntity,
    @Relation(
        parentColumn = "bukuId",
        entityColumn = "id"
    )
    val buku: BukuEntity
)