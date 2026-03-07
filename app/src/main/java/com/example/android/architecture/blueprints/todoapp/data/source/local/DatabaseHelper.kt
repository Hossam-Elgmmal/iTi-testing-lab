package com.example.android.architecture.blueprints.todoapp.data.source.local

import android.app.Application
import androidx.room.Room

object DatabaseHelper {
    @Volatile
    private var INSTANCE: ToDoDatabase? = null

    fun getDatabase(app: Application): ToDoDatabase {
        return INSTANCE ?: synchronized(this) {
            Room.databaseBuilder(
                app.applicationContext,
                ToDoDatabase::class.java, "Tasks.db"
            )
                .build()
                .also {
                    INSTANCE = it
                }
        }
    }

}