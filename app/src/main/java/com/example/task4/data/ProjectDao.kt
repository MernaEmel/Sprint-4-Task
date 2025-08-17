package com.example.task4.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
@Dao
interface ProjectDao {

    @Insert
    suspend fun insertProject(project: Project):Long

    ////suspend version >>> one time snapshot
    @Query("SELECT * FROM projects")
    suspend fun getAllProjectsOnce(): List<Project>



    ////flow version >>> emits updates
    @Query("SELECT * FROM projects")
    fun getAllProjectsFlow(): Flow<List<Project>>


    ///////Live Data


    @Query ("SELECT *FROM projects")
    fun getAllProjectsLiveData(): LiveData<List<Project>>
}

