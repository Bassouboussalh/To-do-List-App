package com.boussalh.todolist.Domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity
data class Reminder(
    var task: String,
    val category: String,
    var selectedDate: String,
    @PrimaryKey(autoGenerate = false)
    val timeInMillis: Long,
    val note: String,
    val isTaken: Boolean = false,
    val isRepeat: Boolean = false
)
