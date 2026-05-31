package com.example.data

import kotlinx.coroutines.flow.Flow

class ReminderRepository(private val reminderDao: ReminderDao) {
    val allReminders: Flow<List<ReminderEntity>> = reminderDao.getAllReminders()

    suspend fun insert(reminder: ReminderEntity) = reminderDao.insertReminder(reminder)

    suspend fun delete(reminder: ReminderEntity) = reminderDao.deleteReminder(reminder)
}
