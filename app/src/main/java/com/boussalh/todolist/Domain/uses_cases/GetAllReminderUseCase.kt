package com.boussalh.todolist.Domain.uses_cases

import com.boussalh.todolist.Domain.repository.ReminderRepository
import javax.inject.Inject

class GetAllReminderUseCase @Inject constructor(private val reminderRepository: ReminderRepository) {
    operator fun invoke() = reminderRepository.getAllReminders()
}