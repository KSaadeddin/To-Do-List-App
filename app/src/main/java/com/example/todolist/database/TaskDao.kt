package com.example.todolist.database

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface TaskDao {
    @Insert
    //TODO: Incorporate onConflictStrategy
    suspend fun insertTask(taskEntry: Task)

    @Delete
    suspend fun deleteTask(taskEntry: Task)

    @Update
    suspend fun updateTask(taskEntry: Task)

    @Query("DELETE FROM task_table")
    suspend fun deleteAllTasks()

    @Query("SELECT * FROM task_table ORDER BY timeStamp DESC")
    fun getAllTasks(): LiveData<List<Task>>

    @Query("SELECT count(title) FROM task_table")
    fun getTasksCount(): Int
}