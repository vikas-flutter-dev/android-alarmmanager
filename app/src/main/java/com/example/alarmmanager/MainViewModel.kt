package com.example.alarmmanager

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.alarmmanager.medication.data.model.Reminder
import com.example.alarmmanager.medication.domain.usecases.DeleteReminderUsecase
import com.example.alarmmanager.medication.domain.usecases.GetAllReminderUsecase
import com.example.alarmmanager.medication.domain.usecases.InsertReminderUsecase
import com.example.alarmmanager.medication.domain.usecases.UpdateReminderUsecase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(
    private val insertReminderUsecase: InsertReminderUsecase,
    private val updateReminderUsecase: UpdateReminderUsecase,
    private val deleteReminderUsecase: DeleteReminderUsecase,
    private val getAllReminderUsecase: GetAllReminderUsecase
    ) : ViewModel() {


    val uiState = getAllReminderUsecase.invoke().map { UiState(it) }
        .stateIn(viewModelScope, started = SharingStarted.Eagerly, UiState())


    fun insert(reminder: Reminder) = viewModelScope.launch {
        insertReminderUsecase.invoke(reminder)
    }

    fun update(reminder: Reminder) = viewModelScope.launch {
        updateReminderUsecase.invoke(reminder)
    }

    fun delete(reminder: Reminder) = viewModelScope.launch {
        deleteReminderUsecase.invoke(reminder)
    }


}

data class UiState (
    val data: List<Reminder> = emptyList()
)