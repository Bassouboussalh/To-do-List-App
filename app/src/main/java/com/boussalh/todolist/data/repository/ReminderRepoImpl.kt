package com.boussalh.todolist.data.repository

import com.boussalh.todolist.Domain.model.Reminder
import com.boussalh.todolist.Domain.repository.ReminderRepository
import com.boussalh.todolist.data.local.ReminderDao
import kotlinx.coroutines.flow.Flow

class ReminderRepoImpl(private val reminderDao: ReminderDao) : ReminderRepository {
    override suspend fun insert(reminder: Reminder) {
        reminderDao.insert(reminder)
    }

    override suspend fun update(reminder: Reminder) {
        reminderDao.update(reminder)
    }

    override suspend fun delete(reminder: Reminder) {
        reminderDao.delete(reminder)
    }

    override fun getAllReminders(): Flow<List<Reminder>> = reminderDao.getAllReminder()

}