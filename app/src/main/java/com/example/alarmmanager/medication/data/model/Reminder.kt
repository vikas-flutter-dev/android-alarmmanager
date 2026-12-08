package com.example.alarmmanager.medication.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Reminder(
    val name: String,
    val dosage: String,
    @PrimaryKey
    val timeInMillis: Long,
    val isTaken: Boolean,
    val isRepeat: Boolean
)
