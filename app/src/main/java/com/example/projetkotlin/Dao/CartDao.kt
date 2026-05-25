package com.example.projetkotlin.Dao

import androidx.room.*
import com.example.projetkotlin.entities.CartProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {
    @Query("SELECT * FROM cart_products ORDER BY addedAt DESC")
    fun getAllFlow(): Flow<List<CartProductEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: CartProductEntity): Long

    @Update
    suspend fun update(item: CartProductEntity)

    @Delete
    suspend fun delete(item: CartProductEntity)

    @Query("DELETE FROM cart_products")
    suspend fun clear()
}