package com.example.projectodeprogramacao5.vm

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectodeprogramacao5.data.AppDatabase
import com.example.projectodeprogramacao5.data.Task
import com.example.projectodeprogramacao5.repository.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel (application: Application) : AndroidViewModel(application){
            private val repo: TaskRepository

            val Tasks = AppDatabase.getInstance(application).taskDao().let { dao ->
            repo = TaskRepository(dao)
            repo.getAll().stateIn(viewModelScope, SharingStarted.Lazily , emptyList())
        }

    fun insert(task: Task) = viewModelScope.launch {
        repo.insert(task)
    }
    fun update(task: Task) = viewModelScope.launch {
        repo.update(task)
    }
    fun delete(task: Task) = viewModelScope.launch {
        repo.delete(task)
    }

    suspend fun getById(id: Long) = repo.getById(id)


}
