package com.example.projectodeprogramacao5.repository

import com.example.projectodeprogramacao5.data.Task
import com.example.projectodeprogramacao5.data.TaskDao
import kotlinx.coroutines.flow.Flow

class TaskRepository (private val dao: TaskDao){

    fun getAll(): Flow<List<Task>> = dao.getAll()
    suspend fun getById(id: Long): Task? = dao.getById(id)
    suspend fun insert(task: Task) = dao.insert(task)
    suspend fun update(task: Task) = dao.update(task)
    suspend fun delete(task: Task) = dao.delete(task)

}