package com.example.alarmmanager.medication.domain.usecases

import com.example.alarmmanager.medication.domain.repository.ReminderRepository
import javax.inject.Inject

class GetAllReminderUsecase @Inject constructor(private val reminderRepository: ReminderRepository) {
    operator fun invoke() = reminderRepository.getAllRepository()
}