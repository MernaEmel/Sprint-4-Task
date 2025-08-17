package com.example.task4.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction

@Dao
interface ProjectTaskDao {
    @Insert
    fun insertCrossRef(CrossRef: TaskProjectCrossRef)


    @Transaction
    @Query("SELECT * FROM projects WHERE id = :projectId ")
    fun getProjectWithTasks(projectId:Int):List<ProjectWithTasks>


    @Transaction
    @Query("SELECT * FROM tasks WHERE id = :taskId")
    fun getTaskWithProjects(taskId:Int):List<TaskWithProjects>
}