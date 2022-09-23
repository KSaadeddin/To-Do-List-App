package com.example.todolist.tasks

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import com.example.todolist.R
import com.example.todolist.database.Task
import com.example.todolist.databinding.FragmentTasksListBinding
import com.example.todolist.viewmodel.TaskViewModel
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class TasksFragment : Fragment() {
	private val viewModel: TaskViewModel by viewModels()

	override fun onCreateView(
		inflater: LayoutInflater,
		container: ViewGroup?,
		savedInstanceState: Bundle?
	): View {
		val binding = FragmentTasksListBinding.inflate(inflater)

		binding.lifecycleOwner = this
		binding.viewModel = viewModel

		val adapter = TasksAdapter { task -> getTaskChecked(task) }

		viewModel.getAllTasks.observe(viewLifecycleOwner) {
			adapter.submitList(it)
		}

		viewLifecycleOwner.lifecycleScope.launchWhenStarted {
			viewModel.taskEvent.collect { event ->
				when (event) {
					is TaskViewModel.TasksEvent.ShowUndoDeleteTaskMessage -> {
						Snackbar.make(requireView(), "Task deleted!", Snackbar.LENGTH_LONG)
							.setAction("UNDO") {
								viewModel.onUndoDeleteClick(event.task)
							}.show()
					}
				}
			}
		}

		binding.apply {
			binding.recyclerView.adapter = adapter
			floatingActionButton.setOnClickListener {
				findNavController().navigate(R.id.action_tasksFragment_to_addTasksFragment)
			}

			ItemTouchHelper(object: ItemTouchHelper.SimpleCallback(0,
				ItemTouchHelper.RIGHT or ItemTouchHelper.LEFT) {
				override fun onMove(
					recyclerView: RecyclerView,
					viewHolder: RecyclerView.ViewHolder,
					target: RecyclerView.ViewHolder
				): Boolean {
					return false
				}

				override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
					val swipedTask = adapter.currentList[viewHolder.adapterPosition]
					viewModel?.onTaskSwiped(swipedTask)
				}
			}).attachToRecyclerView(recyclerView)
		}

		return binding.root
	}

	private fun getTaskChecked(task: Task) {
		viewModel.onTaskItemClicked(task)
	}
}