package com.example.task4.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.task4.data.Project
import com.example.task4.data.ProjectDao
import com.example.task4.data.Task
import com.example.task4.data.TaskDao
import kotlinx.coroutines.flow.Flow

class myViewModel(
    private val projectDao:ProjectDao,
    private val taskDao:TaskDao): ViewModel() {
        /////live Data
        val allProjects :LiveData<List<Project>> = projectDao.getAllProjectsLiveData()
        ////flow
    fun getTaskForProject(taskIds:List<Int>): Flow<List<Task>> {
        return taskDao.getTasksForProject(taskIds)


    }
}