package com.example.task4.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Attachment(
  @PrimaryKey  val id :Int=0,
    val filePath: String,
    val taskId:Int
)
