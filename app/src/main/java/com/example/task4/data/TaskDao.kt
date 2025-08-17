package com.example.task4.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Insert
    suspend fun insertTask(task: Task):Long


    @Query("SELECT * FROM TASKS")
    suspend fun getAllTasks(): List<Task>

    @Query("SELECT  * FROM tasks WHERE id =:taskId")
    suspend fun getTask(taskId: Int):Task?


    //////live data
    @Query("SELECT * FROM tasks WHERE id IN (:taskIds)")
    fun getTasksForProject(taskIds:List<Int>): Flow<List<Task>>
}