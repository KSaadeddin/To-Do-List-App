package com.example.todolist.database

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

internal const val TASK_TABLE_NAME = "task_table"

@Entity(tableName = TASK_TABLE_NAME)
@Parcelize
data class Task(
	@PrimaryKey(autoGenerate = true)
	val id: Int,
	val title: String,
	val priority: Int,
	val timestamp: Long,
	val isDone: Boolean
): Parcelable