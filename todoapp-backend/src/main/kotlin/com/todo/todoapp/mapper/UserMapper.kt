package com.todo.todoapp.mapper

import com.todo.todoapp.dto.Request.UserRequestdto
import com.todo.todoapp.dto.Response.UserResponsedto
import com.todo.todoapp.entity.Role
import com.todo.todoapp.entity.User

object UserMapper {

    fun toEntity(dto: UserRequestdto, encodedPassword: String?): User {

        return User(
            username = dto.username,
            password = encodedPassword,
            role = Role.valueOf(dto.role.uppercase())
        )
    }

    fun toResponse(user: User): UserResponsedto {
        return UserResponsedto(
            id = user.id,
            username = user.username,
            role = user.role.name
        )
    }
}
