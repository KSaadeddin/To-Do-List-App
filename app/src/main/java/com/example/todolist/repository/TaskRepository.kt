package com.example.todolist.repository

import androidx.lifecycle.LiveData
import com.example.todolist.database.Task
import com.example.todolist.database.TaskDao
import javax.inject.Inject

class TaskRepository @Inject constructor(private val taskDao: TaskDao) {
	suspend fun insertTask(taskEntry: Task) = taskDao.insertTask(taskEntry)

	suspend fun updateTaskData(taskEntry: Task) = taskDao.updateTask(taskEntry)

	suspend fun deleteTaskItem(taskEntry: Task) = taskDao.deleteTask(taskEntry)

	suspend fun deleteAll() = taskDao.deleteAllTasks()

	fun getAllTasks(): LiveData<List<Task>> = taskDao.getAllTasks()

	fun getTasksCount() : Int = taskDao.getTasksCount()
}