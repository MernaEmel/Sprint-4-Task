package com.example.task4.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

    @Insert
    suspend fun insertUser(user: User):Long

    @Transaction
    @Query("SELECT * FROM users WHERE id = :userID")
    fun getUserWithProject(userID:Int):Flow<List<UserWithProject>>
}