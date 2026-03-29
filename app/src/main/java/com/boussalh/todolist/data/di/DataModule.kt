package com.boussalh.todolist.data.di

import android.content.Context
import com.boussalh.todolist.Domain.repository.ReminderRepository
import com.boussalh.todolist.data.local.ReminderDao
import com.boussalh.todolist.data.local.ReminderDatabase
import com.boussalh.todolist.data.repository.ReminderRepoImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@InstallIn(SingletonComponent::class)
@Module
object DataModule {

    @Singleton
    @Provides
    fun provideDatabase(@ApplicationContext context: Context): ReminderDatabase {
        return ReminderDatabase.getInstance(context)
    }

    @Provides
    fun provideDao(reminderDatabase: ReminderDatabase): ReminderDao{
        return reminderDatabase.getReminderDao()
    }

    @Provides
    fun provideReminderRepo(reminderDao: ReminderDao): ReminderRepository {
        return ReminderRepoImpl(reminderDao)
    }

}