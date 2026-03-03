package com.todo.todoapp.dto.Request


import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull

data class TodoRequestdto(

    val id: Long? = null,

    @field:NotBlank(message = "Title is required")
    val title: String,

    @field:NotBlank(message = "Description is required")
    val description: String,

    @field:NotBlank(message = "Status is required")
    val status: String,

    @field:NotNull(message = "UserId is required")
    val userId: Long
)
