package com.example.alarmmanager.medication.domain.usecases

import com.example.alarmmanager.medication.data.model.Reminder
import com.example.alarmmanager.medication.domain.repository.ReminderRepository
import javax.inject.Inject

class InsertReminderUsecase @Inject constructor(private val reminderRepository: ReminderRepository) {
    suspend operator fun invoke(reminder: Reminder) = reminderRepository.insertRepository(reminder)
}