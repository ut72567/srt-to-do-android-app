package com.srt.todo

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.srt.todo.databinding.ActivityMainBinding
import com.srt.todo.databinding.DialogAddTodoBinding

/**
 * Main screen displaying the Todo list, filter controls, and navigation to the About screen.
 */
class MainActivity : AppCompatActivity() {

    private enum class Filter {
        ALL,
        ACTIVE,
        COMPLETED
    }

    private lateinit var binding: ActivityMainBinding
    private lateinit var storage: TodoStorage
    private lateinit var adapter: TodoAdapter

    private val allTodos = mutableListOf<TodoItem>()
    private var currentFilter = Filter.ALL

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        storage = TodoStorage(this)

        setupRecyclerView()
        setupFilters()
        setupFab()

        allTodos.addAll(storage.loadTodos())
        renderTodos()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_about -> {
                startActivity(Intent(this, AboutActivity::class.java))
                true
            }
            R.id.action_clear_completed -> {
                clearCompletedTodos()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun setupRecyclerView() {
        adapter = TodoAdapter(
            onToggleCompleted = { todo -> toggleTodo(todo) },
            onDeleteClick = { todo -> deleteTodo(todo) }
        )
        binding.rvTodos.layoutManager = LinearLayoutManager(this)
        binding.rvTodos.adapter = adapter
    }

    private fun setupFilters() {
        binding.chipGroupFilter.setOnCheckedStateChangeListener { _, checkedIds ->
            currentFilter = when (checkedIds.firstOrNull()) {
                R.id.chipActive -> Filter.ACTIVE
                R.id.chipCompleted -> Filter.COMPLETED
                else -> Filter.ALL
            }
            renderTodos()
        }
    }

    private fun setupFab() {
        binding.fabAddTodo.setOnClickListener {
            showAddTodoDialog()
        }
    }

    private fun showAddTodoDialog() {
        val dialogBinding = DialogAddTodoBinding.inflate(layoutInflater)
        val dialog = MaterialAlertDialogBuilder(this)
            .setTitle(R.string.add_todo)
            .setView(dialogBinding.root)
            .setPositiveButton(R.string.save, null)
            .setNegativeButton(R.string.cancel, null)
            .create()

        dialog.setOnShowListener {
            val saveButton = dialog.getButton(AlertDialog.BUTTON_POSITIVE)
            saveButton.setOnClickListener {
                val title = dialogBinding.etTitle.text?.toString()?.trim().orEmpty()
                val note = dialogBinding.etNote.text?.toString()?.trim().orEmpty()

                if (title.isEmpty()) {
                    dialogBinding.tilTitle.error = getString(R.string.todo_title_required)
                    return@setOnClickListener
                }

                dialogBinding.tilTitle.error = null
                addTodo(title, note)
                dialog.dismiss()
            }
        }

        dialog.show()
    }

    private fun addTodo(title: String, note: String) {
        allTodos.add(0, TodoItem(title = title, note = note))
        storage.saveTodos(allTodos)
        renderTodos()
    }

    private fun toggleTodo(target: TodoItem) {
        val index = allTodos.indexOfFirst { it.id == target.id }
        if (index != -1) {
            allTodos[index] = allTodos[index].copy(isCompleted = !target.isCompleted)
            storage.saveTodos(allTodos)
            renderTodos()
        }
    }

    private fun deleteTodo(target: TodoItem) {
        allTodos.removeAll { it.id == target.id }
        storage.saveTodos(allTodos)
        renderTodos()
    }

    private fun clearCompletedTodos() {
        if (allTodos.any { it.isCompleted }) {
            allTodos.removeAll { it.isCompleted }
            storage.saveTodos(allTodos)
            renderTodos()
        }
    }

    private fun renderTodos() {
        val filtered = when (currentFilter) {
            Filter.ALL -> allTodos.toList()
            Filter.ACTIVE -> allTodos.filter { !it.isCompleted }
            Filter.COMPLETED -> allTodos.filter { it.isCompleted }
        }

        adapter.submitList(filtered)

        val activeCount = allTodos.count { !it.isCompleted }
        val completedCount = allTodos.size - activeCount
        binding.tvSummary.text = getString(R.string.task_count_format, activeCount, completedCount)

        binding.emptyStateLayout.visibility = if (filtered.isEmpty()) View.VISIBLE else View.GONE
        binding.rvTodos.visibility = if (filtered.isEmpty()) View.GONE else View.VISIBLE
    }
}
