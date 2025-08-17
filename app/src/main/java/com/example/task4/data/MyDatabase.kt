package com.example.task4.data

import android.content.Context
import android.provider.CalendarContract.Instances
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters

@Database(
    entities = [User::class,Task::class,Project::class,Attachment::class,TaskProjectCrossRef::class],
    version = 4,
    exportSchema = true)

@TypeConverters (Converters::class)

abstract class MyDatabase:RoomDatabase() {

    abstract fun userDao():UserDao
    abstract fun taskDao():TaskDao
    abstract fun projectDao():ProjectDao
    abstract fun attachment():AttachmentDao
    abstract fun projectTaskDao(): ProjectTaskDao



    companion object{
        @Volatile
        private  var INSTANCE: MyDatabase? = null
        fun getInstance(context: Context): MyDatabase{
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MyDatabase::class.java,
                    "my_database"
                ).fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }}


    }
}