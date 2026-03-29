package com.boussalh.todolist.Domain.uses_cases

import com.boussalh.todolist.Domain.model.Reminder
import com.boussalh.todolist.Domain.repository.ReminderRepository
import javax.inject.Inject

class InsertUserCase @Inject constructor(private val reminderRepository: ReminderRepository) {
    suspend operator fun invoke(reminder: Reminder) = reminderRepository.insert(reminder)
}