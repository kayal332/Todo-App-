package com.todo.todoapp.repository

import com.todo.todoapp.entity.Todo
import org.springframework.data.jpa.repository.JpaRepository

interface TodoRepository : JpaRepository<Todo, Long> {

    fun findByAssignedUserId(userId: Long): List<Todo>
}
