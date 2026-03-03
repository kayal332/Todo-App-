package com.todo.todoapp.mapper

import com.todo.todoapp.dto.Request.TodoRequestdto
import com.todo.todoapp.dto.Response.TodoResponsedto
import com.todo.todoapp.entity.Todo
import com.todo.todoapp.entity.User

object TodoMapper {

    fun toEntity(dto: TodoRequestdto, user: User): Todo {
        return Todo(
            title = dto.title,
            description = dto.description,
            assignedUser = user
        )
    }

    fun toResponse(todo: Todo): TodoResponsedto {
        return TodoResponsedto(
            id = todo.id,
            title = todo.title,
            description = todo.description,
            status = todo.status.name,
            username = todo.assignedUser?.username ?: ""
        )
    }
}
