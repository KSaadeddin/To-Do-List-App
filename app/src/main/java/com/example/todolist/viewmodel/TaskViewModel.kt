package com.example.todolist.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.todolist.database.Task
import com.example.todolist.database.TaskDatabase
import com.example.todolist.repository.TaskRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {
	//TODO: Inject taskDao via HILT and don't let the view model know about it
	private val taskDao = TaskDatabase.getDatabase(application).taskDao()

	//TODO: Inject repository as a dependency using HILT
	private val repository: TaskRepository = TaskRepository(taskDao)
	val getAllTasks: LiveData<List<Task>> = repository.getAllTasks()

	fun insert(taskEntry: Task) {
		viewModelScope.launch(Dispatchers.IO) {
			repository.insertTask(taskEntry)
		}
	}

	fun onTaskItemClicked(task: Task) {
		viewModelScope.launch(Dispatchers.IO) {
			val isDone = task.isDone
			val updatedTask = task.copy(isDone = !isDone)
			repository.updateTaskData(updatedTask)
		}
	}

	fun delete(taskEntry: Task) {
		viewModelScope.launch(Dispatchers.IO) {
			repository.deleteTaskItem(taskEntry)
		}
	}

	fun update(taskEntry: Task) {
		viewModelScope.launch(Dispatchers.IO) {
			repository.updateTaskData(taskEntry)
		}
	}

	fun deleteAll() {
		viewModelScope.launch(Dispatchers.IO) {
			repository.deleteAll()
		}
	}
}