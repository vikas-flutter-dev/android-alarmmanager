package com.example.alarmmanager.medication.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.alarmmanager.medication.data.model.Reminder

@Database(entities = [Reminder::class], version = 1)
abstract class ReminderDatabase : RoomDatabase() {
    companion object {
        fun getDatabaseInstance(context: Context) = Room.databaseBuilder(context, ReminderDatabase::class.java, "reminder_db").build()
    }

    abstract fun getReminderDao() : ReminderDao
}