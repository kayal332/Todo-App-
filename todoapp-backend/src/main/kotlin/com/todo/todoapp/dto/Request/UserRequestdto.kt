package com.todo.todoapp.dto.Request

import jakarta.validation.constraints.NotBlank

data class UserRequestdto(

    @field:NotBlank(message = "Username is required")
    val username: String,

    @field:NotBlank(message = "Password is required")
    val password: String,

    @field:NotBlank(message = "Role is required")
    val role: String
)
