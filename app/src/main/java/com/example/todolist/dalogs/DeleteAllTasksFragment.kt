package com.example.todolist.dalogs

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.viewModels
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DeleteAllTasksFragment : DialogFragment() {
    private val viewModel : DeleteAllTasksViewModel by viewModels()

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog =
        AlertDialog.Builder(requireContext())
            .setTitle("Deleting All Tasks")
            .setMessage("Are you sure you want to delete all tasks?")
            .setPositiveButton("Yes") {
                _, _->
                viewModel.onConfirmDeleteAllTasks()
            }
            .setNegativeButton("No", null)
            .create()
}