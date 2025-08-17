package com.example.task4.data

import androidx.room.Entity
import androidx.room.PrimaryKey
////one to many
@Entity("projects")
data class Project(
   @PrimaryKey val id :Int=0,
    val title:String,
    val ownerId:Int///fk
)
