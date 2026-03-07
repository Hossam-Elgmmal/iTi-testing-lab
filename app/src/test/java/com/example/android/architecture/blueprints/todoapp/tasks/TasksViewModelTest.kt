package com.example.android.architecture.blueprints.todoapp.tasks

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.android.architecture.blueprints.todoapp.getOrAwaitValue
import junit.framework.TestCase.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TasksViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    lateinit var tasksViewModel: TasksViewModel

    @Before
    fun beforeTest() {
        tasksViewModel = TasksViewModel(ApplicationProvider.getApplicationContext())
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