package com.example.alarmmanager.medication.data.di

import android.content.Context
import com.example.alarmmanager.medication.data.local.ReminderDao
import com.example.alarmmanager.medication.data.local.ReminderDatabase
import com.example.alarmmanager.medication.data.repository.ReminderRepositoryImpl
import com.example.alarmmanager.medication.domain.repository.ReminderRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataObject {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context) : ReminderDatabase = ReminderDatabase.getDatabaseInstance(context)

    @Provides
    @Singleton
    fun provideReminderDao(database: ReminderDatabase) : ReminderDao = database.getReminderDao()

    @Provides
    @Singleton
    fun provideReminderRepository(reminderDao: ReminderDao) : ReminderRepository {
        return ReminderRepositoryImpl(reminderDao)
    }
}