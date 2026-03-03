package com.todo.todoapp.service

import com.todo.todoapp.dto.Request.TodoRequestdto
import com.todo.todoapp.dto.Request.TodoUpdatedto
import com.todo.todoapp.dto.Response.TodoResponsedto
import com.todo.todoapp.entity.Role
import com.todo.todoapp.entity.TodoStatus
import com.todo.todoapp.mapper.TodoMapper
import com.todo.todoapp.repository.TodoRepository
import com.todo.todoapp.repository.UserRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException
import org.springframework.security.core.context.SecurityContextHolder


@Service
@Transactional
class TodoService(
    private val todoRepository: TodoRepository,
    private val userRepository: UserRepository
) {

    fun createTodo(dto: TodoRequestdto): TodoResponsedto {

        val user = userRepository.findById(dto.userId)
            .orElseThrow {
                ResponseStatusException(HttpStatus.NOT_FOUND, "User not found")
            }

        val todo = TodoMapper.toEntity(dto, user)
        todo.assignedUser = user
        val saved = todoRepository.save(todo)

        return TodoMapper.toResponse(saved)
    }
    fun getMyTodos(): List<TodoResponsedto> {
        val auth = SecurityContextHolder.getContext().authentication
        val username = auth?.name

        val user = userRepository.findByUsername(username)
            ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "User not found")

        //  If ADMIN → return all tasks
        if (user.role == Role.ADMIN) {
            return todoRepository.findAll()
                .map { TodoMapper.toResponse(it) }
        }

        //  If USER → return only assigned tasks
        return todoRepository.findByAssignedUserId(user.id!!)
            .map { TodoMapper.toResponse(it) }
    }

    fun getTodosByUser(userId: Long): List<TodoResponsedto> {

        val auth = SecurityContextHolder.getContext().authentication
        val loggedUsername = auth?.name
        val role = auth?.authorities?.first()?.authority

        val user = userRepository.findById(userId)
            .orElseThrow {
                ResponseStatusException(HttpStatus.NOT_FOUND, "User not found")
            }

        // If USER role → allow only own data
        if (role == "ROLE_USER") {

            val loggedUser = userRepository.findByUsername(loggedUsername)
                ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "User not found")

            if (loggedUser.id != userId) {
                throw ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied")
            }
        }

        return todoRepository.findByAssignedUserId(userId)
            .map { TodoMapper.toResponse(it) }
    }

    fun deleteTodo(id: Long) {

        val todo = todoRepository.findById(id)
            .orElseThrow {
                ResponseStatusException(HttpStatus.NOT_FOUND, "Todo not found")
            }

        todoRepository.delete(todo)
    }

    fun updateStatus(dto: TodoUpdatedto): TodoResponsedto {

        val todoId = dto.id
            ?: throw ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Todo id is required"
            )

        val existing = todoRepository.findById(todoId)
            .orElseThrow {
                ResponseStatusException(HttpStatus.NOT_FOUND, "Todo not found")
            }

        val auth = SecurityContextHolder.getContext().authentication
        val loggedUsername = auth?.name
        val role = auth?.authorities?.first()?.authority

        // If USER → can update only their own todo
        if (role == "ROLE_USER") {

            val loggedUser = userRepository.findByUsername(loggedUsername)
                ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "User not found")

            if (existing.assignedUser?.id != loggedUser.id) {
                throw ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied")
            }
        }

        try {
            existing.status = TodoStatus.valueOf(dto.status.uppercase())
        } catch (ex: IllegalArgumentException) {
            throw ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Invalid status value"
            )
        }

        val updated = todoRepository.save(existing)
        return TodoMapper.toResponse(updated)
    }
}