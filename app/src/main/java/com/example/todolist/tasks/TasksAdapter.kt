package com.example.todolist.tasks

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.todolist.database.Task
import com.example.todolist.databinding.ListRowBinding

class TasksAdapter(
    val onChecked: (Task) -> Unit
) : ListAdapter<Task, TasksAdapter.ViewHolder>(TaskDiffCallback) {
    companion object TaskDiffCallback: DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(oldItem: Task, newItem: Task) = oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Task, newItem: Task) = oldItem == newItem
    }

    inner class ViewHolder(private val binding: ListRowBinding, onChecked: (Task) -> Unit): RecyclerView.ViewHolder(binding.root) {
        fun bind(task: Task) {
            binding.apply {
                binding.task = task
                checkBox.isChecked = task.isDone
                checkBox.setOnClickListener {
                    onChecked(task)
                    //onChecked.getTaskChecked(task)
                }
                executePendingBindings()
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(ListRowBinding.inflate(LayoutInflater.from(parent.context), parent, false), onChecked)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentItem = getItem(position)
        holder.bind(currentItem)
    }

    interface IOnChecked {
        fun getTaskChecked(task: Task)
    }
}
