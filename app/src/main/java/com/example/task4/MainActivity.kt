package com.example.task4

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.task4.data.MyDatabase
import com.example.task4.data.Project
import com.example.task4.data.ProjectDao
import com.example.task4.data.ProjectWithTasks
import com.example.task4.data.Task
import com.example.task4.data.TaskDao
import com.example.task4.data.TaskProjectCrossRef
import com.example.task4.data.User
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContentView(R.layout.activity_main)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets

        val db =MyDatabase.getInstance(this)
        lifecycleScope.launch {
            val user1Id = db.userDao().insertUser(User(name = "Merna", email = "Merna@example.com"))
            val user2Id = db.userDao().insertUser(User(name = "Mariam", email = "Mariam@example.com"))

            Log.d("DB_TEST", "Inserted Users: $user1Id, $user2Id")
//            val project1Id = db.projectDao().insertProject(Project(title = "Android App", ownerId = user1Id.toInt()))
//            val project2Id = db.projectDao().insertProject(Project(title = "Machine Learning", ownerId = user2Id.toInt()))
//
//            Log.d("DB_TEST", "Inserted Projects: $project1Id, $project2Id")
//
            val projectId1 = db.projectDao().insertProject(Project(title = "Project 1", ownerId = 1)).toInt()
            val projectId2 = db.projectDao().insertProject(Project(title = "Project 2", ownerId = 2)).toInt()

            val taskId1 = db.taskDao().insertTask(Task(description = "Task 1")).toInt()
            val taskId2 = db.taskDao().insertTask(Task(description = "Task 2")).toInt()


            db.projectTaskDao().insertCrossRef(TaskProjectCrossRef(taskId1, projectId1))
            db.projectTaskDao().insertCrossRef(TaskProjectCrossRef(taskId2, projectId1))
            db.projectTaskDao().insertCrossRef(TaskProjectCrossRef(taskId2, projectId2))

//            val projectWithTasks = db.projectTaskDao().getProjectWithTasks(projectId1)
//            Log.d("DB_TEST", "Project: ${projectWithTasks.}")
//            projectWithTasks.tasks.forEach {
//                Log.d("DB_TEST", "Task: ${it.description}")
//            }

            val projectWithTaskList = db.projectTaskDao().getProjectWithTasks(projectId1)
            for (projectWithTasks in projectWithTaskList) {
                Log.d("DB_TEST", "Project: ${projectWithTasks.project.title}")
                projectWithTasks.tasks.forEach {
                    Log.d("DB_TEST", "samples: ${it.description}")
                }


                val taskWithProjectsList = db.projectTaskDao().getTaskWithProjects(taskId1)
                for (taskWithProjects in taskWithProjectsList) {
                    Log.d("DB_TEST", "Project: ${taskWithProjects.task.description}")
                    taskWithProjects.projects.forEach {
                        Log.d("DB_TEST", "samples: ${it.title}")
                    }
                }


                val task = Task(
                    description = "tttttttttt",
                    subtasks = listOf("subtask1", "subtask2", "subtask3")

                )
                db.taskDao().insertTask(task)

                val tasks = db.taskDao().getAllTasks()
                tasks.forEach {
                    Log.d("DB_TEST", "Task: ${it.description}, Subtasks: ${it.subtasks}")
                }



                val result = db.projectTaskDao().getProjectWithTasks(1)
                Log.d("DB_TEST","Project with Tasks : $result")




                //////suspend version
                val projectOnce = db.projectDao().getAllProjectsOnce()
                Log.d("DAO_TEST", "Suspend projects: $projectOnce")

                //////flow version
                launch {
                    db.projectDao().getAllProjectsFlow().collect(){
                        projects -> Log.d("DAO_TEST", "Flow emission: $projects")
                    }
                }
                kotlinx.coroutines.delay(3000)
                db.projectDao().insertProject(Project(title = "project 3", ownerId = user1Id.toInt()))
            }




        }
        }
    }
