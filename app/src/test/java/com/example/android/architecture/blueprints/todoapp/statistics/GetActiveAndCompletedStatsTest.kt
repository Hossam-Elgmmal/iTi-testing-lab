package com.example.android.architecture.blueprints.todoapp.statistics

import com.example.android.architecture.blueprints.todoapp.data.Task
import junit.framework.TestCase.assertEquals
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.MatcherAssert.assertThat
import org.junit.Test

class GetActiveAndCompletedStatsTest {

    @Test
    fun getActiveAndCompletedStats_noCompleted_returnsZeroCompleted() {

        val list = listOf(
            Task(title = "title1", isCompleted = false),
            Task(title = "title2", isCompleted = false),
        )

        val result = getActiveAndCompletedStats(list)

        assertEquals(0f, result.completedTasksPercent)
        assertEquals(100f, result.activeTasksPercent)

        assertThat(result.activeTasksPercent, `is`(100f))
    }

    @Test
    fun `getActiveAndCompletedStats 2 Completed 3 Active returns 40 and 60`() {

        val list = listOf(
            Task(title = "title1", isCompleted = true),
            Task(title = "title2", isCompleted = true),
            Task(title = "title3", isCompleted = false),
            Task(title = "title4", isCompleted = false),
            Task(title = "title5", isCompleted = false),
        )

        val result = getActiveAndCompletedStats(list)

        assertEquals(40f, result.completedTasksPercent)
        assertEquals(60f, result.activeTasksPercent)

    }
    @Test
    fun getActiveAndCompletedStats_emptyList_returnsZeroCompletedZeroActive() {

        val list = emptyList<Task>()

        val result = getActiveAndCompletedStats(list)

        assertEquals(0f, result.completedTasksPercent)
        assertEquals(0f, result.activeTasksPercent)

    }
    @Test
    fun getActiveAndCompletedStats_nullList_returnsZeroCompletedZeroActive() {

        val list = null

        val result = getActiveAndCompletedStats(list)

        assertEquals(0f, result.completedTasksPercent)
        assertEquals(0f, result.activeTasksPercent)

    }

}