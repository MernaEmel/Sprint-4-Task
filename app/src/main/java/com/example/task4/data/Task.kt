package com.example.task4.data

import android.app.ActivityManager.TaskDescription
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity("tasks")

data class Task(
   @PrimaryKey val id:Int=0,
    val description: String,
   /////// val projectId:Int
   val subtasks: List<String> = emptyList()//////
)
