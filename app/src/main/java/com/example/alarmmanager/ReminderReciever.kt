package com.example.alarmmanager

import android.Manifest.permission.POST_NOTIFICATIONS
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.ContextCompat
import com.example.alarmmanager.medication.data.model.Reminder
import com.example.alarmmanager.medication.presentation.REMINDER
import com.google.gson.Gson

class ReminderReciever: BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        val reminderJson = intent?.getStringExtra(REMINDER)
        val reminder = Gson().fromJson(reminderJson, Reminder::class.java))

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(context, POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED) {
                val doneIntent = Intent(context, ReminderReciever::class.java).apply {
                    putExtra(REMINDER, reminderJson)
                    action = "REJECT"
                }
                val donePendingIntent = PendingIntent.getBroadcast(
                    context,
                    reminder.timeInMillis.toInt(),
                    doneIntent,
                    PendingIntent.FLAG_IMMUTABLE
                )
            }
        }
    }

}