package com.example.task4.data

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.Index
import androidx.room.Junction
import androidx.room.Relation

@Entity(
    tableName = "task_project_cross_ref",
    primaryKeys = ["taskId", "projectId"],
    indices = [Index(value = ["taskId"]), Index(value = ["projectId"])]
)
data class TaskProjectCrossRef(
    val taskId :Int,
    val projectId:Int
)




data class TaskWithProjects(
    @Embedded val task: Task,
    @Relation(
        parentColumn = "id", // task.id
        entityColumn = "id", // project.id
        associateBy = Junction(
            value = TaskProjectCrossRef::class,
            parentColumn = "taskId",
            entityColumn = "projectId"
        )
    )
    val projects: List<Project>
)


data class ProjectWithTasks(
    @Embedded val project: Project,
    @Relation(
        parentColumn = "id", // project.id
        entityColumn = "id", // task.id
        associateBy = Junction(
            value = TaskProjectCrossRef::class,
            parentColumn = "projectId",
            entityColumn = "taskId"
        )
    )
    val tasks: List<Task>
)
