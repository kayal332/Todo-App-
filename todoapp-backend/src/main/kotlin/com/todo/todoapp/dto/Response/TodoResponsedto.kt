package com.todo.todoapp.dto.Response

data class TodoResponsedto(
    val id: Long,
    val title: String,
    val description: String,
    val status: String,
    val username: String
)
