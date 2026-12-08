package com.example.alarmmanager.medication.domain.repository

import com.example.alarmmanager.medication.data.model.Reminder
import kotlinx.coroutines.flow.Flow

interface ReminderRepository {
    suspend fun insertRepository(reminder: Reminder)
    suspend fun updateRepository(reminder: Reminder)
    suspend fun deleteRepository(reminder: Reminder)
    fun getAllRepository() : Flow<List<Reminder>>
}