package com.srt.todo

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TodoItemTest {

    @Test
    fun newTodoItem_hasExpectedDefaults() {
        val item = TodoItem(title = "Read documentation")

        assertEquals("Read documentation", item.title)
        assertEquals("", item.note)
        assertFalse(item.isCompleted)
        assertTrue(item.id.isNotBlank())
    }

    @Test
    fun twoTodoItems_haveUniqueIds() {
        val first = TodoItem(title = "Task 1")
        val second = TodoItem(title = "Task 2")

        assertNotEquals(first.id, second.id)
    }
}
