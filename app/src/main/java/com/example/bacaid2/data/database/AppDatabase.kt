package com.example.bacaid2.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.bacaid2.data.dao.BukuDao
import com.example.bacaid2.data.dao.PeminjamanDao
import com.example.bacaid2.data.dao.UserDao
import com.example.bacaid2.data.entity.BukuEntity
import com.example.bacaid2.data.entity.PeminjamanEntity
import com.example.bacaid2.data.entity.UserEntity

@Database(entities = [UserEntity::class, BukuEntity::class, PeminjamanEntity::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun bukuDao(): BukuDao
    abstract fun peminjamanDao(): PeminjamanDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "baca_id_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}