package com.todo.todoapp.repository

import com.todo.todoapp.entity.Role
import com.todo.todoapp.entity.User
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository : JpaRepository<User, Long> {

    fun findByUsername(username: String?): User?
    fun findByRole(role: Role):List<User>
}
