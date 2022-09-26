package com.example.todolist.dalogs

import androidx.hilt.lifecycle.ViewModelInject
import androidx.lifecycle.ViewModel
import com.example.todolist.di.AppModule
import com.example.todolist.repository.TaskRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class DeleteAllTasksViewModel @ViewModelInject constructor(
    private val tasksRepository: TaskRepository,
    @AppModule.ApplicationScope private val applicationScope: CoroutineScope
): ViewModel() {
    fun onConfirmDeleteAllTasks() = applicationScope.launch {
        tasksRepository.deleteAll()
    }
}