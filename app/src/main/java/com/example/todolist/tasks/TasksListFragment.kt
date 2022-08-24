package com.example.todolist.tasks

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.todolist.R
import com.example.todolist.database.Task
import com.example.todolist.databinding.FragmentTasksListBinding
import com.example.todolist.viewmodel.TaskViewModel

class TasksFragment : Fragment(), TasksAdapter.IOnChecked {
	private val viewModel: TaskViewModel by viewModels()

	override fun onCreateView(
		inflater: LayoutInflater,
		container: ViewGroup?,
		savedInstanceState: Bundle?
	): View {
		val binding = FragmentTasksListBinding.inflate(inflater)

		binding.lifecycleOwner = this
		binding.viewModel = viewModel

		val adapter = TasksAdapter(this)

		viewModel.getAllTasks.observe(viewLifecycleOwner) {
			adapter.submitList(it)
		}

		viewModel.getAllTasks.observe(viewLifecycleOwner) {}

		binding.apply {
			binding.recyclerView.adapter = adapter
			//binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
			floatingActionButton.setOnClickListener {
				findNavController().navigate(R.id.action_tasksFragment_to_addTasksFragment)
			}
		}

		return binding.root
	}

	override fun getTaskChecked(task: Task) {
		viewModel.onTaskItemClicked(task)
	}
}