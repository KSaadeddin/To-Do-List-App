package com.example.todolist.util

import android.graphics.Color
import android.widget.TextView
import androidx.databinding.BindingAdapter

@BindingAdapter("setPriority")
fun setPriority(view: TextView, priority: Int) {
    when(priority) {
        0 -> {
            view.text = "High Priority"
            view.setTextColor(Color.RED)
        }

        1 -> {
            view.text = "Medium Priority"
            view.setTextColor(Color.MAGENTA)
        }

        else -> {
            view.text = "Low Priority"
            view.setTextColor(Color.GREEN)
        }
    }
}