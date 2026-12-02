package com.srt.todo

import java.util.UUID

/**
 * Represents a single task in the Todo list.
 */
data class TodoItem(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val note: String = "",
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
