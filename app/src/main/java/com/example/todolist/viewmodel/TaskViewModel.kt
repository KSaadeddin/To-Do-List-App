package com.example.todolist.viewmodel

import android.app.Application
import androidx.hilt.lifecycle.ViewModelInject
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.todolist.database.Task
import com.example.todolist.repository.TaskRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

class TaskViewModel @ViewModelInject constructor(
	application: Application,
	private val repository: TaskRepository
	) : AndroidViewModel(application) {
	val getAllTasks: LiveData<List<Task>> = repository.getAllTasks()
	private val taskEventChannel = Channel<TasksEvent>()
	val taskEvent = taskEventChannel.receiveAsFlow()

	fun insert(taskEntry: Task) = viewModelScope.launch(Dispatchers.IO) {
			repository.insertTask(taskEntry)
		}

	fun onTaskItemClicked(task: Task) = viewModelScope.launch(Dispatchers.IO) {
			val isDone = task.isDone
			val updatedTask = task.copy(isDone = !isDone)
			repository.updateTaskData(updatedTask)
		}

	fun delete(taskEntry: Task) = viewModelScope.launch(Dispatchers.IO) {
			repository.deleteTaskItem(taskEntry)
		}

	fun update(taskEntry: Task) = viewModelScope.launch(Dispatchers.IO) {
			repository.updateTaskData(taskEntry)
		}

	fun onDeleteAllTasksConfirmed() = viewModelScope.launch {
		taskEventChannel.send(TasksEvent.NavigateToDeleteAllTasksScreen)
	}

    fun onTaskSwiped(task: Task) = viewModelScope.launch {
		repository.deleteTaskItem(task)
		taskEventChannel.send(TasksEvent.ShowUndoDeleteTaskMessage(task))
	}

	fun onUndoDeleteClick(task: Task) = viewModelScope.launch {
		repository.insertTask(task)
	}

	sealed class TasksEvent {
		data class ShowUndoDeleteTaskMessage(val task: Task) : TasksEvent()
		object NavigateToDeleteAllTasksScreen : TasksEvent()
	}
}