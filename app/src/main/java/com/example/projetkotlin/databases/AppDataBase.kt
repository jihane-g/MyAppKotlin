package com.example.projetkotlin.databases

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.projetkotlin.Dao.CartDao
import com.example.projetkotlin.Dao.FavoriteDao
import com.example.projetkotlin.Dao.UserDao
import com.example.projetkotlin.entities.CartProductEntity
import com.example.projetkotlin.entities.UserEntity
import com.example.projetkotlin.entities.FavoriteEntity


@Database(entities = [UserEntity::class, CartProductEntity::class, FavoriteEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun cartDao(): CartDao
    abstract fun favoriteDao(): FavoriteDao

}
