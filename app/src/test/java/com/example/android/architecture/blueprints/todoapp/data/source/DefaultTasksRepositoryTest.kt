package com.example.android.architecture.blueprints.todoapp.data.source

import com.example.android.architecture.blueprints.todoapp.data.Result
import com.example.android.architecture.blueprints.todoapp.data.Task
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.MatcherAssert.assertThat
import org.junit.Before
import org.junit.Test


class DefaultTasksRepositoryTest {


    lateinit var repository: DefaultTasksRepository
    val remoteList = mutableListOf(
        Task(title = "title1"),
        Task(title = "title2"),
        Task(title = "title3"),
    )
    val localList = mutableListOf(
        Task(title = "title4"),
        Task(title = "title5")
    )

    @OptIn(ExperimentalCoroutinesApi::class)
    @Before
    fun createRepository() {
        repository = DefaultTasksRepository(
            FakeDataSource(remoteList),
            FakeDataSource(localList),
            UnconfinedTestDispatcher()
        )
    }

    @Test
    fun `delete all tasks then size is zero`() = runTest {
        repository.deleteAllTasks()
        val result = repository.getTasks(false) as Result.Success
        assertThat(result.data.size, `is`(0))
    }

    @Test
    fun `save task then find task in list`() = runTest {
        val newTask = Task(title = "title6")
        repository.saveTask(newTask)
        val result = repository.getTasks(false) as Result.Success
        assertThat(result.data.find { it.id == newTask.id }, `is`(newTask))
    }

    @Test
    fun `get tasks and force update then list is remote list`() = runTest {
        val result = repository.getTasks(true) as Result.Success
        assertThat(result.data == remoteList, `is`(true))
    }

}