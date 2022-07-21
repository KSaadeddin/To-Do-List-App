package com.example.todolist.add

import android.os.Bundle
import android.text.TextUtils
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.todolist.R
import com.example.todolist.database.Task
import com.example.todolist.databinding.FragmentAddTasksBinding
import com.example.todolist.databinding.FragmentTasksListBinding
import com.example.todolist.viewmodel.TaskViewModel

class AddTasksFragment : Fragment() {
    private val viewModel: TaskViewModel by viewModels()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val binding = FragmentAddTasksBinding.inflate(inflater)

        val myAdapter =  ArrayAdapter<String> (
            requireActivity(),
            android.R.layout.simple_spinner_dropdown_item,
            resources.getStringArray(R.array.priorities)
        )

        binding.apply {
            spinner.adapter = myAdapter
            btnAddTask.setOnClickListener {
                if (TextUtils.isEmpty(enterTask.text)) {
                    Toast.makeText(requireContext(), "Please enter task name!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                val taskName = enterTask.text.toString()
                val taskPriority = spinner.selectedItemPosition

                val taskEntry = Task(
                    0,
                    taskName,
                    taskPriority,
                    System.currentTimeMillis()
                )

                viewModel.insert(taskEntry)
                Toast.makeText(requireContext(), "Task added successfully!", Toast.LENGTH_SHORT).show()
                findNavController().navigate(R.id.action_addTasksFragment_to_tasksFragment)
            }
        }
        return binding.root
    }
}