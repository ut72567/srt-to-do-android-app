package com.srt.todo

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

/**
 * Persists Todo items locally using SharedPreferences and JSON serialization.
 */
class TodoStorage(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadTodos(): List<TodoItem> {
        val rawJson = prefs.getString(KEY_TODOS, null) ?: return emptyList()
        return try {
            val array = JSONArray(rawJson)
            buildList(array.length()) {
                for (index in 0 until array.length()) {
                    val obj = array.getJSONObject(index)
                    add(
                        TodoItem(
                            id = obj.getString(FIELD_ID),
                            title = obj.getString(FIELD_TITLE),
                            note = obj.optString(FIELD_NOTE, ""),
                            isCompleted = obj.optBoolean(FIELD_COMPLETED, false),
                            createdAt = obj.optLong(FIELD_CREATED_AT, 0L)
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun saveTodos(items: List<TodoItem>) {
        val array = JSONArray()
        items.forEach { item ->
            val obj = JSONObject().apply {
                put(FIELD_ID, item.id)
                put(FIELD_TITLE, item.title)
                put(FIELD_NOTE, item.note)
                put(FIELD_COMPLETED, item.isCompleted)
                put(FIELD_CREATED_AT, item.createdAt)
            }
            array.put(obj)
        }
        prefs.edit().putString(KEY_TODOS, array.toString()).apply()
    }

    private companion object {
        const val PREFS_NAME = "srt_todo_prefs"
        const val KEY_TODOS = "todos_json"
        const val FIELD_ID = "id"
        const val FIELD_TITLE = "title"
        const val FIELD_NOTE = "note"
        const val FIELD_COMPLETED = "isCompleted"
        const val FIELD_CREATED_AT = "createdAt"
    }
}
