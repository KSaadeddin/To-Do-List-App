package com.example.todolist.repository

import androidx.lifecycle.LiveData
import com.example.todolist.database.TaskDao
import com.example.todolist.database.TaskEntry

class TaskRepository(val taskDao: TaskDao) {
    suspend fun insertTask(taskEntry: TaskEntry) = taskDao.insertTask(taskEntry)

    suspend fun updateTaskData(taskEntry: TaskEntry) = taskDao.updateTask(taskEntry)

    suspend fun deleteTaskItem(taskEntry: TaskEntry) = taskDao.deleteTask(taskEntry)

    suspend fun deleteAll() {
        taskDao.deleteAllTasks()
    }

    fun getAllTasks() : LiveData<List<TaskEntry>> = taskDao.getAllTasks()
}