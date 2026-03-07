package com.example.android.architecture.blueprints.todoapp.data.source

import androidx.lifecycle.LiveData
import com.example.android.architecture.blueprints.todoapp.data.Result
import com.example.android.architecture.blueprints.todoapp.data.Task

class FakeDataSource(
    val tasksList: MutableList<Task>? = mutableListOf()
) : TasksDataSource {

    override suspend fun deleteAllTasks() {
        tasksList?.clear()
    }

    override suspend fun getTask(taskId: String): Result<Task> {
        return Result.Success(
            tasksList?.find { it.id == taskId } ?: throw Exception("Task not found")
        )
    }

    override suspend fun saveTask(task: Task) {
        tasksList?.add(task)
    }

    override suspend fun getTasks(): Result<List<Task>> {
        return Result.Success(tasksList ?: emptyList())
    }

    override fun observeTasks(): LiveData<Result<List<Task>>> {
        TODO("Not yet implemented")
    }

    override suspend fun refreshTasks() {
        TODO("Not yet implemented")
    }

    override fun observeTask(taskId: String): LiveData<Result<Task>> {
        TODO("Not yet implemented")
    }

    override suspend fun refreshTask(taskId: String) {
        TODO("Not yet implemented")
    }

    override suspend fun completeTask(task: Task) {
        TODO("Not yet implemented")
    }

    override suspend fun completeTask(taskId: String) {
        TODO("Not yet implemented")
    }

    override suspend fun activateTask(task: Task) {
        TODO("Not yet implemented")
    }

    override suspend fun activateTask(taskId: String) {
        TODO("Not yet implemented")
    }

    override suspend fun clearCompletedTasks() {
        TODO("Not yet implemented")
    }

    override suspend fun deleteTask(taskId: String) {
        TODO("Not yet implemented")
    }
}