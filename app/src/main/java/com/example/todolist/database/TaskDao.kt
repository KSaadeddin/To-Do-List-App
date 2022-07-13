package com.example.todolist.database

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface TaskDao {
    @Insert
    suspend fun insertTask(taskEntry: TaskEntry)

    @Delete
    suspend fun deleteTask(taskEntry: TaskEntry)

    @Update
    suspend fun updateTask(taskEntry: TaskEntry)

    @Query("DELETE FROM task_table")
    suspend fun deleteAllTasks()

    @Query("SELECT * FROM task_table ORDER BY timeStamp DESC")
    fun getAllTasks(): LiveData<List<TaskEntry>>
}