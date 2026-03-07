package com.example.android.architecture.blueprints.todoapp.tasks

import androidx.lifecycle.MutableLiveData
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.android.architecture.blueprints.todoapp.data.source.TaskRepository
import com.example.android.architecture.blueprints.todoapp.getOrAwaitValue
import io.mockk.every
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TasksViewModelTest {

    private lateinit var tasksViewModel: TasksViewModel
    private lateinit var tasksRepository: TaskRepository

    @Before
    fun beforeTest() {
        tasksRepository = mockk()

        every { tasksRepository.observeTasks() } returns MutableLiveData()

        tasksViewModel = TasksViewModel(
            tasksRepository
        )
    }


    @Test
    fun addNewTask() {
        tasksViewModel.addNewTask()
        val value = tasksViewModel.newTaskEvent.getOrAwaitValue()
        assert(value.getContentIfNotHandled() == Unit)
    }

    @Test
    fun setFiltering() {
        TasksFilterType.entries.forEach { type ->

            tasksViewModel.setFiltering(type)

            val currentFilteringLabel = tasksViewModel.currentFilteringLabel.getOrAwaitValue()
            val noTasksLabel = tasksViewModel.noTasksLabel.getOrAwaitValue()
            val noTaskIconRes = tasksViewModel.noTaskIconRes.getOrAwaitValue()
            val tasksAddViewVisible = tasksViewModel.tasksAddViewVisible.getOrAwaitValue()

            assertEquals(type.filteringLabelString, currentFilteringLabel)
            assertEquals(type.noTasksLabelString, noTasksLabel)
            assertEquals(type.noTaskIconDrawable, noTaskIconRes)
            assertEquals(type.tasksAddVisible, tasksAddViewVisible)

        }
    }
}