package com.example.todolist.database

import androidx.room.Entity
import androidx.room.PrimaryKey

internal const val TASK_TABLE_NAME = "task_table"

@Entity(tableName = TASK_TABLE_NAME)
data class Task(
	@PrimaryKey(autoGenerate = true)
	val id: Int,
	val title: String,
	val priority: Int,
	val timestamp: Long,
	var isDone: Boolean
)