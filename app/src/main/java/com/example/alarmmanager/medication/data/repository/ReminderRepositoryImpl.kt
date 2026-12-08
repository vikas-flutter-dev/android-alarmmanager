package com.example.alarmmanager.medication.data.repository

import com.example.alarmmanager.medication.data.local.ReminderDao
import com.example.alarmmanager.medication.data.model.Reminder
import com.example.alarmmanager.medication.domain.repository.ReminderRepository
import kotlinx.coroutines.flow.Flow

class ReminderRepositoryImpl(private val reminderDao: ReminderDao) : ReminderRepository {
    override suspend fun insertRepository(reminder: Reminder) {
        reminderDao.insertReminder(reminder)
    }

    override suspend fun updateRepository(reminder: Reminder) {
        reminderDao.updateReminder(reminder)
    }

    override suspend fun deleteRepository(reminder: Reminder) {
        reminderDao.deleteReminder(reminder)
    }

    override fun getAllRepository(): Flow<List<Reminder>> {
        return reminderDao.getAllReminder()
    }

}