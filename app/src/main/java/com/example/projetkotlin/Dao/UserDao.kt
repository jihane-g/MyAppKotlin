package com.example.projetkotlin.Dao

import androidx.room.*
import com.example.projetkotlin.entities.UserEntity

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(user: UserEntity)

    @Query("SELECT * FROM users LIMIT 1")
    suspend fun getAnyUser(): UserEntity?

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUser(email: String): UserEntity?

    @Query("DELETE FROM users WHERE email = :email")
    suspend fun deleteByEmail(email: String)
}
