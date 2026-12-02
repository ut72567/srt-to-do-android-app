package com.srt.todo

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.srt.todo.databinding.ItemTodoBinding

/**
 * RecyclerView adapter displaying Todo cards with completion toggle and delete actions.
 */
class TodoAdapter(
    private val onToggleCompleted: (TodoItem) -> Unit,
    private val onDeleteClick: (TodoItem) -> Unit
) : ListAdapter<TodoItem, TodoAdapter.TodoViewHolder>(TodoDiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val binding = ItemTodoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TodoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TodoViewHolder(
        private val binding: ItemTodoBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: TodoItem) {
            binding.tvTodoTitle.text = item.title

            if (item.note.isBlank()) {
                binding.tvTodoNote.visibility = View.GONE
            } else {
                binding.tvTodoNote.visibility = View.VISIBLE
                binding.tvTodoNote.text = item.note
            }

            // Detach listener before updating checked state to prevent recycled-view callbacks.
            binding.cbCompleted.setOnCheckedChangeListener(null)
            binding.cbCompleted.isChecked = item.isCompleted

            applyCompletionStyle(item.isCompleted)

            binding.cbCompleted.setOnCheckedChangeListener { _, _ ->
                onToggleCompleted(item)
            }
            binding.root.setOnClickListener {
                onToggleCompleted(item)
            }
            binding.btnDelete.setOnClickListener {
                onDeleteClick(item)
            }
        }

        private fun applyCompletionStyle(isCompleted: Boolean) {
            val context = binding.root.context
            if (isCompleted) {
                binding.tvTodoTitle.paintFlags =
                    binding.tvTodoTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                binding.tvTodoTitle.setTextColor(
                    ContextCompat.getColor(context, R.color.on_surface_muted)
                )
            } else {
                binding.tvTodoTitle.paintFlags =
                    binding.tvTodoTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
                binding.tvTodoTitle.setTextColor(
                    ContextCompat.getColor(context, R.color.on_surface)
                )
            }
        }
    }

    private object TodoDiffCallback : DiffUtil.ItemCallback<TodoItem>() {
        override fun areItemsTheSame(oldItem: TodoItem, newItem: TodoItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: TodoItem, newItem: TodoItem): Boolean {
            return oldItem == newItem
        }
    }
}
